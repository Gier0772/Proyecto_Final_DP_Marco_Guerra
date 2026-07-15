package com.espacioconecta.sistemas_reservas.controller;

import com.espacioconecta.sistemas_reservas.model.Client;
import com.espacioconecta.sistemas_reservas.repository.ClientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClientRepository clientRepository;

    public ClienteController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/nuevo")
    public String showCreateForm(Model model) {
        model.addAttribute("pageTitle", "Nuevo Cliente");
        return "create-client";
    }

    @PostMapping("/crear")
    public String createClient(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            Model model) {

        try {
            // Validar que el email no esté duplicado
            if (clientRepository.findAll().stream().anyMatch(c -> c.getEmail().equals(email))) {
                model.addAttribute("error", "❌ Ya existe un cliente con ese email");
                model.addAttribute("pageTitle", "Nuevo Cliente");
                return "create-client";
            }

            Client client = new Client(name, email, phone);
            clientRepository.save(client);
            // ✅ MENSAJE EN CONSOLA
            System.out.println("\n👤 [CLIENTE] Nuevo cliente registrado:");
            System.out.println("   Nombre: " + client.getName());
            System.out.println("   Email: " + client.getEmail());
            System.out.println("   Teléfono: " + client.getPhone());
            System.out.println("   ID: " + client.getId());
            System.out.println("   Fecha de registro: " + client.getRegistrationDate());
            System.out.println("   Registro exitoso en la base de datos.\n");

            model.addAttribute("message", "✅ Cliente creado exitosamente: " + client.getName());
            model.addAttribute("pageTitle", "Nuevo Cliente");

        } catch (Exception e) {
            model.addAttribute("error", "❌ Error al crear cliente: " + e.getMessage());
            model.addAttribute("pageTitle", "Nuevo Cliente");
        }

        return "create-client";
    }
}