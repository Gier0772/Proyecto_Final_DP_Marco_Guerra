package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Space;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Proxy - Controla el acceso al servicio de espacios.
 * Verifica autenticación, permisos y aplica caché para consultas frecuentes.
 */
public class SpaceServiceProxy implements SpaceService {

    private final RealSpaceService realService;
    private final Map<String, String> userRoles = new HashMap<>();
    private final Map<String, Boolean> availabilityCache = new HashMap<>();
    private String currentUser;

    public SpaceServiceProxy(RealSpaceService realService) {
        this.realService = realService;
        // Inicializar roles de ejemplo
        userRoles.put("admin", "ADMIN");
        userRoles.put("cliente", "CLIENT");
        userRoles.put("recepcion", "RECEPTION");
    }

    /**
     * Autentica a un usuario.
     */
    public boolean login(String username, String role) {
        if (userRoles.containsKey(username) && userRoles.get(username).equals(role)) {
            this.currentUser = username;
            System.out.println("✅ Usuario autenticado: " + username + " (" + role + ")");
            return true;
        }
        System.out.println("❌ Autenticación fallida para: " + username);
        return false;
    }

    /**
     * Cierra sesión del usuario actual.
     */
    public void logout() {
        if (currentUser != null) {
            System.out.println("👋 Usuario cerró sesión: " + currentUser);
            currentUser = null;
        }
    }

    /**
     * Verifica que el usuario esté autenticado.
     */
    private void checkAuthentication() {
        if (currentUser == null) {
            throw new SecurityException("Usuario no autenticado. Por favor, inicie sesión.");
        }
    }

    /**
     * Verifica que el usuario tenga permiso de administrador.
     */
    private void checkAdminPermission() {
        checkAuthentication();
        String role = userRoles.get(currentUser);
        if (!"ADMIN".equals(role)) {
            throw new SecurityException("Permiso denegado. Se requiere rol de administrador.");
        }
    }

    @Override
    public Space getSpace(Long id) {
        checkAuthentication();
        System.out.println("🔍 Proxy: Consultando espacio " + id + " por usuario: " + currentUser);
        return realService.getSpace(id);
    }

    @Override
    public List<Space> getAllSpaces() {
        checkAuthentication();
        System.out.println("🔍 Proxy: Listando todos los espacios por usuario: " + currentUser);
        return realService.getAllSpaces();
    }

    @Override
    public boolean isAvailable(Long spaceId, LocalDateTime start, LocalDateTime end) {
        checkAuthentication();

        // Caché de disponibilidad (Flyweight pattern implícito)
        String cacheKey = spaceId + "_" + start.toString() + "_" + end.toString();

        if (availabilityCache.containsKey(cacheKey)) {
            System.out.println("💾 Proxy: Usando caché para disponibilidad de espacio " + spaceId);
            return availabilityCache.get(cacheKey);
        }

        System.out.println("🔍 Proxy: Consultando disponibilidad de espacio " + spaceId);
        boolean available = realService.isAvailable(spaceId, start, end);

        // Guardar en caché
        availabilityCache.put(cacheKey, available);
        System.out.println("💾 Proxy: Caché guardado para espacio " + spaceId);

        return available;
    }

    @Override
    public Space createSpace(Space space) {
        checkAdminPermission();
        System.out.println("🔐 Proxy: Usuario " + currentUser + " está creando un nuevo espacio");
        return realService.createSpace(space);
    }

    @Override
    public Space updateSpace(Long id, Space space) {
        checkAdminPermission();
        System.out.println("🔐 Proxy: Usuario " + currentUser + " está actualizando espacio " + id);
        return realService.updateSpace(id, space);
    }

    @Override
    public void deleteSpace(Long id) {
        checkAdminPermission();
        System.out.println("🔐 Proxy: Usuario " + currentUser + " está eliminando espacio " + id);
        realService.deleteSpace(id);
    }

    /**
     * Limpia la caché de disponibilidad.
     */
    public void clearCache() {
        availabilityCache.clear();
        System.out.println("🗑️ Proxy: Caché limpiada");
    }

    /**
     * Obtiene el usuario actual.
     */
    public String getCurrentUser() {
        return currentUser;
    }

    /**
     * Verifica si hay un usuario autenticado.
     */
    public boolean isAuthenticated() {
        return currentUser != null;
    }
}