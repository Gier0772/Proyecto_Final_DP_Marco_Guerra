package com.espacioconecta.sistemas_reservas.behavioral;

import java.util.Stack;

/**
 * Invoker - Gestiona la ejecución de comandos y permite deshacer.
 */
public class CommandInvoker {

    private final Stack<ReservationCommand> commandHistory = new Stack<>();
    private final Stack<ReservationCommand> redoStack = new Stack<>();

    /**
     * Ejecuta un comando y lo guarda en el historial.
     */
    public void executeCommand(ReservationCommand command) {
        System.out.println("\n" + "=".repeat(60));
        command.execute();
        commandHistory.push(command);
        redoStack.clear(); // Limpiar redo al ejecutar un nuevo comando
        System.out.println("=".repeat(60));
    }

    /**
     * Deshace el último comando ejecutado.
     */
    public void undo() {
        if (commandHistory.isEmpty()) {
            System.out.println("⚠️ No hay comandos para deshacer");
            return;
        }

        ReservationCommand lastCommand = commandHistory.pop();
        System.out.println("\n" + "=".repeat(60));
        System.out.println("↩️ Deshaciendo: " + lastCommand.getOperationName());
        lastCommand.undo();
        redoStack.push(lastCommand);
        System.out.println("=".repeat(60));
    }

    /**
     * Rehace el último comando deshecho.
     */
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("⚠️ No hay comandos para rehacer");
            return;
        }

        ReservationCommand command = redoStack.pop();
        System.out.println("\n" + "=".repeat(60));
        System.out.println("▶️ Rehaciendo: " + command.getOperationName());
        command.execute();
        commandHistory.push(command);
        System.out.println("=".repeat(60));
    }

    /**
     * Muestra el historial de comandos ejecutados.
     */
    public void showHistory() {
        if (commandHistory.isEmpty()) {
            System.out.println("📜 Historial vacío");
            return;
        }

        System.out.println("\n📜 Historial de comandos (" + commandHistory.size() + "):");
        int index = 1;
        for (ReservationCommand cmd : commandHistory) {
            System.out.println("   " + index + ". " + cmd.getOperationName());
            index++;
        }
        System.out.println();
    }

    /**
     * Limpia el historial de comandos.
     */
    public void clearHistory() {
        commandHistory.clear();
        redoStack.clear();
        System.out.println("🗑️ Historial limpiado");
    }

    /**
     * Obtiene la cantidad de comandos en el historial.
     */
    public int getHistorySize() {
        return commandHistory.size();
    }
}