package com.espacioconecta.sistemas_reservas.config;

/**
 * Clase Singleton que centraliza la configuración global del sistema.
 * Garantiza que solo exista una única instancia en toda la aplicación.
 */
public class SystemConfig {

    // Única instancia de la clase (Singleton)
    private static SystemConfig instance;

    // Configuraciones del sistema
    private String coworkingName;
    private String currency;
    private double taxRate;
    private int maxReservationsPerDay;

    /**
     * Constructor privado para evitar instanciación externa.
     */
    private SystemConfig() {
        // Valores por defecto
        this.coworkingName = "Espacio Conecta";
        this.currency = "PEN";
        this.taxRate = 0.18; // 18% IGV
        this.maxReservationsPerDay = 5;
    }

    /**
     * Método estático que devuelve la única instancia de la clase.
     * Implementa lazy initialization (la instancia se crea cuando se necesita por
     * primera vez).
     */
    public static SystemConfig getInstance() {
        if (instance == null) {
            instance = new SystemConfig();
        }
        return instance;
    }

    // Getters y Setters
    public String getCoworkingName() {
        return coworkingName;
    }

    public void setCoworkingName(String coworkingName) {
        this.coworkingName = coworkingName;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getMaxReservationsPerDay() {
        return maxReservationsPerDay;
    }

    public void setMaxReservationsPerDay(int maxReservationsPerDay) {
        this.maxReservationsPerDay = maxReservationsPerDay;
    }

    @Override
    public String toString() {
        return "SystemConfig{" +
                "coworkingName='" + coworkingName + '\'' +
                ", currency='" + currency + '\'' +
                ", taxRate=" + taxRate +
                ", maxReservationsPerDay=" + maxReservationsPerDay +
                '}';
    }
}