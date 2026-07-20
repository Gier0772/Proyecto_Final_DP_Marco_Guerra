# 🏢 Sistema de Reservas - Espacio Conecta

**Aplicación Spring Boot para la gestión de reservas de espacios de coworking, con implementación de patrones de diseño.**

---

## 📋 Descripción General

El sistema permite gestionar reservas de espacios (salas de reuniones, oficinas privadas, auditorios, coworking) con funcionalidades de facturación, notificaciones y cálculo de precios. Está diseñado siguiendo los principios de **Diseño Orientado a Patrones** (GoF) y **GRASP**, asegurando un código limpio, extensible y mantenible.

---

## 🎯 Tecnologías y Herramientas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17+ | Lenguaje de programación principal |
| **Spring Boot** | 3.5.16 | Framework principal (MVC, JPA, Web) |
| **Maven** | 4.0.0 | Gestión de dependencias y construcción |
| **Thymeleaf** | - | Motor de plantillas para vistas |
| **Spring Data JPA** | - | Persistencia de datos |
| **H2 / MySQL** | - | Base de datos (según configuración) |

---

## 📂 Estructura del Proyecto
src/main/java/com/espacioconecta/sistemas_reservas/
├── SistemasReservasApplication.java # Clase principal de Spring Boot
│
├── creational/ # PATRONES CREACIONALES
│ ├── SpaceFactory.java # Abstract Factory
│ ├── AuditoriumFactory.java
│ ├── CoworkingFactory.java
│ ├── MeetingRoomSmallFactory.java
│ ├── MeetingRoomLargeFactory.java
│ ├── PrivateOfficeFactory.java
│ ├── InvoiceGenerator.java # Factory Method
│ ├── PeruInvoiceGenerator.java
│ ├── USAInvoiceGenerator.java
│ ├── ReportFormatter.java # Factory Method
│ └── PeruReportFormatter.java
│
├── structural/ # PATRONES ESTRUCTURALES
│ ├── EmailAdapter.java # Adapter
│ ├── NotificationService.java
│ ├── ReservationDecorator.java # Decorator
│ ├── CateringDecorator.java
│ ├── EquipmentDecorator.java
│ ├── PremiumServicesDecorator.java
│ ├── CoworkingFacade.java # Facade
│ ├── SpaceServiceProxy.java # Proxy
│ ├── RealSpaceService.java
│ ├── SpaceService.java
│ ├── SpaceComponent.java # Composite
│ ├── SpaceComposite.java
│ ├── IndividualSpace.java
│ ├── SpaceImplementation.java # Bridge
│ ├── MeetingRoomImplementation.java
│ ├── OfficeImplementation.java
│ └── AuditoriumImplementation.java
│
├── behavioral/ # PATRONES DE COMPORTAMIENTO
│ ├── ReservationState.java # State
│ ├── CreatedState.java
│ ├── ConfirmedState.java
│ ├── InProgressState.java
│ ├── CompletedState.java
│ ├── CancelledState.java
│ ├── StateContext.java
│ ├── ReservationCommand.java # Command
│ ├── CreateReservationCommand.java
│ ├── CancelReservationCommand.java
│ ├── CommandInvoker.java
│ ├── ReservationObserver.java # Observer
│ ├── EmailNotifier.java
│ ├── SMSNotifier.java
│ ├── DashboardNotifier.java
│ ├── ReservationEventManager.java
│ ├── PricingStrategy.java # Strategy
│ ├── StandardPricing.java
│ ├── EarlyBirdPricing.java
│ ├── LastMinutePricing.java
│ ├── VipPricing.java
│ ├── PricingContext.java
│ ├── ReservationMemento.java # Memento
│ └── ReservationCaretaker.java
│
├── grasp/ # PRINCIPIOS GRASP
│ ├── ReservationCreator.java # Creator
│ ├── ReservationController.java # Controller
│ ├── SpaceExpert.java # Expert
│ └── PricingCalculator.java # Pure Fabrication
│
├── model/ # MODELO DE DATOS (MVC)
│ ├── Client.java
│ ├── Reservation.java
│ ├── Invoice.java
│ ├── Space.java
│ ├── Service.java
│ ├── ReservationStatus.java
│ └── SpaceType.java
│
├── repository/ # REPOSITORIOS JPA
│ ├── ClientRepository.java
│ ├── ReservationRepository.java
│ ├── InvoiceRepository.java
│ ├── SpaceRepository.java
│ └── ServiceRepository.java
│
├── controller/ # CONTROLADORES (MVC)
│ ├── WebController.java
│ └── ClienteController.java
│
├── config/ # CONFIGURACIÓN
│ └── SystemConfig.java
│
└── demo/ # DEMO (clases de prueba)

---

## 🏛️ Patrones de Diseño Implementados

### 🔹 Creacionales

| Patrón | Clases | Uso |
|--------|--------|-----|
| **Abstract Factory** | `SpaceFactory` y subclases | Creación de diferentes tipos de espacios (auditorio, coworking, sala de reuniones, oficina privada) |
| **Factory Method** | `InvoiceGenerator`, `ReportFormatter` | Generación de facturas y reportes según país (Perú, USA) |

### 🔹 Estructurales

| Patrón | Clases | Uso |
|--------|--------|-----|
| **Adapter** | `EmailAdapter`, `NotificationService` | Adaptación de servicios de notificación externos |
| **Bridge** | `SpaceImplementation` y subclases | Separación entre tipo de espacio y su implementación |
| **Composite** | `SpaceComponent`, `SpaceComposite` | Manejo jerárquico de espacios (individuales y compuestos) |
| **Decorator** | `ReservationDecorator` y subclases | Agregado dinámico de servicios adicionales (catering, equipos, premium) |
| **Facade** | `CoworkingFacade` | Interfaz simplificada para el subsistema de coworking |
| **Proxy** | `SpaceServiceProxy` | Control de acceso y caché para servicios de espacio |

### 🔹 Comportamiento

| Patrón | Clases | Uso |
|--------|--------|-----|
| **State** | `ReservationState` y subclases | Manejo del ciclo de vida de una reserva (creada, confirmada, en curso, completada, cancelada) |
| **Command** | `ReservationCommand` y subclases | Encapsulamiento de operaciones sobre reservas (crear, cancelar) |
| **Observer** | `ReservationObserver` y subclases | Notificaciones automáticas por email, SMS o dashboard |
| **Strategy** | `PricingStrategy` y subclases | Cálculo dinámico de precios según tipo de usuario (estándar, early bird, última hora, VIP) |
| **Memento** | `ReservationMemento`, `ReservationCaretaker` | Guardado y restauración del estado de reservas (undo/redo) |

### 🔹 Principios GRASP

| Principio | Clases | Uso |
|-----------|--------|-----|
| **Creator** | `ReservationCreator` | Creación de objetos de reserva |
| **Controller** | `ReservationController` | Controlador de eventos del sistema |
| **Expert** | `SpaceExpert` | Responsable de información sobre espacios |
| **Pure Fabrication** | `PricingCalculator` | Cálculo de precios (clase artificial para alta cohesión) |

---

## 🚀 Cómo Ejecutar el Proyecto

### 1. Clonar el repositorio
```bash
git clone https://github.com/Gier0772/Proyecto_Final_DP_Marco_Guerra.git
cd sistemas-reservas
mvn clean install
mvn spring-boot:run

**Luego abre tu navegador y ve a:**

http://localhost:8080


📬 Contacto
Autor: Marco Antonio Guerra Picon
Curso: Diseño de Patrones
Institución: UTP-Universidad Tecnologica del Perú
Fecha: 19/07/2026

---

📄 Licencia
Este proyecto es de uso académico y está bajo la licencia MIT.


---