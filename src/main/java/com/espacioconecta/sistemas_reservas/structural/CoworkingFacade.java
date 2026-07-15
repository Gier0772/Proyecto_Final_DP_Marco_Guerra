package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.*;
import com.espacioconecta.sistemas_reservas.behavioral.*;
import com.espacioconecta.sistemas_reservas.creational.CoworkingFactory;
import com.espacioconecta.sistemas_reservas.creational.InvoiceGenerator;
import com.espacioconecta.sistemas_reservas.creational.PeruCoworkingFactory;
import com.espacioconecta.sistemas_reservas.repository.*;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class CoworkingFacade {

    private final ClientRepository clientRepository;
    private final SpaceRepository spaceRepository;
    private final ServiceRepository serviceRepository;
    private final ReservationRepository reservationRepository;
    private final InvoiceRepository invoiceRepository;

    private final ReservationEventManager eventManager;
    private final CoworkingFactory factory;
    private PricingContext pricingContext;
    private boolean dataInitialized = false;

    public CoworkingFacade(ClientRepository clientRepository,
            SpaceRepository spaceRepository,
            ServiceRepository serviceRepository,
            ReservationRepository reservationRepository,
            InvoiceRepository invoiceRepository) {
        this.clientRepository = clientRepository;
        this.spaceRepository = spaceRepository;
        this.serviceRepository = serviceRepository;
        this.reservationRepository = reservationRepository;
        this.invoiceRepository = invoiceRepository;
        this.eventManager = new ReservationEventManager();
        this.factory = new PeruCoworkingFactory();
        this.pricingContext = new PricingContext(new StandardPricing());

        eventManager.addObserver(new EmailNotifier());
        eventManager.addObserver(new SMSNotifier());
        eventManager.addObserver(new DashboardNotifier());

        initializeSampleData();
    }

    @Transactional
    private void initializeSampleData() {
        if (dataInitialized) {
            return;
        }

        System.out.println("\n📦 Inicializando datos de ejemplo en la base de datos...");

        try {
            // Crear espacios
            Space space1 = new Space("Sala Ejecutiva A", "Sala con pizarra y proyector", 6, 50.0,
                    SpaceType.MEETING_ROOM_SMALL);
            Space space2 = new Space("Sala Grande B", "Sala para reuniones grandes", 12, 80.0,
                    SpaceType.MEETING_ROOM_LARGE);
            Space space3 = new Space("Oficina Privada 101", "Oficina con escritorio y silla ergonómica", 2, 35.0,
                    SpaceType.PRIVATE_OFFICE);
            Space space4 = new Space("Auditorio Central", "Auditorio con capacidad para 40 personas", 40, 120.0,
                    SpaceType.AUDITORIUM);

            spaceRepository.save(space1);
            spaceRepository.save(space2);
            spaceRepository.save(space3);
            spaceRepository.save(space4);

            // Crear servicios
            Service service1 = new Service("Proyector 4K", "Proyector de alta definición", 15.0);
            Service service2 = new Service("Catering Básico", "Café, té y galletas por persona", 10.0);
            Service service3 = new Service("Pizarra Digital", "Pizarra interactiva con conectividad", 20.0);
            Service service4 = new Service("Equipo de Videoconferencia", "Cámara y micrófono para reuniones virtuales",
                    25.0);

            serviceRepository.save(service1);
            serviceRepository.save(service2);
            serviceRepository.save(service3);
            serviceRepository.save(service4);

            // Crear clientes
            Client client1 = new Client("Ana García", "ana@email.com", "999123456");
            Client client2 = new Client("Carlos Ruiz", "carlos@email.com", "999654321");
            Client client3 = new Client("María López", "maria@email.com", "987654321");

            clientRepository.save(client1);
            clientRepository.save(client2);
            clientRepository.save(client3);

            dataInitialized = true;

            System.out.println("✅ Datos de ejemplo inicializados correctamente.");
            System.out.println("   - " + spaceRepository.count() + " espacios");
            System.out.println("   - " + serviceRepository.count() + " servicios");
            System.out.println("   - " + clientRepository.count() + " clientes");
        } catch (Exception e) {
            System.err.println("❌ Error al inicializar datos de ejemplo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Transactional
    public Reservation createReservation(Long clientId, Long spaceId, LocalDateTime startTime, LocalDateTime endTime,
            List<Long> serviceIds, String pricingStrategyType) {
        System.out.println("\n📝 Creando reserva...");

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con ID: " + clientId));

        Space space = spaceRepository.findById(spaceId)
                .orElseThrow(() -> new IllegalArgumentException("Espacio no encontrado con ID: " + spaceId));

        List<Service> services = new ArrayList<>();
        if (serviceIds != null) {
            for (Long serviceId : serviceIds) {
                Service service = serviceRepository.findById(serviceId)
                        .orElseThrow(() -> new IllegalArgumentException("Servicio no encontrado con ID: " + serviceId));
                services.add(service);
            }
        }

        configurePricingStrategy(pricingStrategyType);

        Reservation.Builder builder = new Reservation.Builder()
                .withClient(client)
                .withSpace(space)
                .withStartTime(startTime)
                .withEndTime(endTime);

        for (Service service : services) {
            builder.withService(service);
        }

        Reservation reservation = builder.build();
        double calculatedPrice = pricingContext.calculatePrice(reservation);
        reservation.setTotalCost(calculatedPrice);

        // Guardar reserva inicial (estado CREATED)
        reservation = reservationRepository.save(reservation);

        // Confirmar la reserva (State: CREATED → CONFIRMED)
        StateContext stateContext = new StateContext(reservation);
        stateContext.confirm();

        // Actualizar en base de datos
        reservation = reservationRepository.save(reservation);

        // Notificar observadores (Observer)
        eventManager.notifyObservers(reservation, "CONFIRMADA");

        // ✅ GENERAR Y PERSISTIR FACTURA
        InvoiceGenerator invoiceGenerator = factory.createInvoiceGenerator();
        String invoiceText = invoiceGenerator.generateInvoice(reservation);
        System.out.println("\n📄 Factura generada:");
        System.out.println(invoiceText);

        // Crear entidad Invoice y guardar en BD
        Invoice invoice = new Invoice(reservation, reservation.getTotalCost());
        invoice.markAsPaid("Efectivo");
        invoiceRepository.save(invoice);

        // Asociar la factura a la reserva y guardar
        reservation.setInvoice(invoice);
        reservationRepository.save(reservation);

        System.out.println("\n✅ Reserva creada exitosamente con ID: " + reservation.getId());
        return reservation;
    }

    @Transactional
    public void cancelReservation(Long reservationId) {
        System.out.println("\n❌ Cancelando reserva #" + reservationId + "...");
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con ID: " + reservationId));

        StateContext stateContext = new StateContext(reservation);
        stateContext.cancel();

        reservationRepository.save(reservation);
        eventManager.notifyObservers(reservation, "CANCELADA");
        System.out.println("✅ Reserva #" + reservationId + " cancelada exitosamente");
    }

    // ============================================================
    // ✅ MÉTODO startReservation CON LOGS DE DEPURACIÓN
    // ============================================================
    @Transactional
    public void startReservation(Long reservationId) {
        System.out.println("\n🔍 [startReservation] Iniciando para ID: " + reservationId);

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con ID: " + reservationId));

        System.out.println("🔍 [startReservation] Estado actual en BD: " + reservation.getStatus());

        StateContext stateContext = new StateContext(reservation);
        stateContext.start();

        reservation = reservationRepository.save(reservation);
        System.out.println("✅ [startReservation] Nuevo estado en BD: " + reservation.getStatus());

        eventManager.notifyObservers(reservation, "INICIADA");
        System.out.println("✅ [startReservation] Reserva #" + reservationId + " iniciada correctamente");
    }

    @Transactional
    public void completeReservation(Long reservationId) {
        System.out.println("\n🔍 [completeReservation] Completando para ID: " + reservationId);

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada con ID: " + reservationId));

        System.out.println("🔍 [completeReservation] Estado actual en BD: " + reservation.getStatus());

        StateContext stateContext = new StateContext(reservation);
        stateContext.complete();

        reservation = reservationRepository.save(reservation);
        System.out.println("✅ [completeReservation] Nuevo estado en BD: " + reservation.getStatus());

        eventManager.notifyObservers(reservation, "COMPLETADA");
        System.out.println("✅ [completeReservation] Reserva #" + reservationId + " completada correctamente");
    }

    @Transactional(readOnly = true)
    public List<Reservation> getAllReservationsWithDetails() {
        List<Reservation> reservations = reservationRepository.findAll();
        for (Reservation r : reservations) {
            Hibernate.initialize(r.getClient());
            Hibernate.initialize(r.getSpace());
            Hibernate.initialize(r.getServices());
            Hibernate.initialize(r.getInvoice());
        }
        return reservations;
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public List<Space> getAllSpaces() {
        return spaceRepository.findAll();
    }

    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    private void configurePricingStrategy(String strategyType) {
        if (strategyType == null) {
            pricingContext.setStrategy(new StandardPricing());
            return;
        }

        switch (strategyType.toLowerCase()) {
            case "earlybird":
                pricingContext.setStrategy(new EarlyBirdPricing());
                break;
            case "lastminute":
                pricingContext.setStrategy(new LastMinutePricing());
                break;
            case "vip":
                pricingContext.setStrategy(new VipPricing());
                break;
            case "standard":
            default:
                pricingContext.setStrategy(new StandardPricing());
                break;
        }
    }

    public ReservationEventManager getEventManager() {
        return eventManager;
    }

    public PricingContext getPricingContext() {
        return pricingContext;
    }

    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingContext.setStrategy(strategy);
    }
}