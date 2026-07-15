package com.espacioconecta.sistemas_reservas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SistemasReservasApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemasReservasApplication.class, args);
		System.out.println("\n============================================================");
		System.out.println("  🚀 ESPACIO CONECTA - SISTEMA DE RESERVAS");
		System.out.println("  📌 Aplicación iniciada correctamente");
		System.out.println("  🌐 Accede a: http://localhost:8080");
		System.out.println("  🗄️  Consola H2: http://localhost:8080/h2-console");
		System.out.println("============================================================\n");
	}
}