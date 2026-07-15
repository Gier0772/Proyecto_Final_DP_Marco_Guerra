package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;

/**
 * Contexto que utiliza el State Pattern para delegar el comportamiento.
 */
public class StateContext {

    private ReservationState state;
    private final Reservation reservation;

    public StateContext(Reservation reservation) {
        this.reservation = reservation;
        setStateFromStatus(reservation.getStatus());
    }

    private void setStateFromStatus(ReservationStatus status) {
        switch (status) {
            case CREATED:
                this.state = new CreatedState();
                break;
            case CONFIRMED:
                this.state = new ConfirmedState();
                break;
            case IN_PROGRESS:
                this.state = new InProgressState();
                break;
            case COMPLETED:
                this.state = new CompletedState();
                break;
            case CANCELLED:
                this.state = new CancelledState();
                break;
            default:
                this.state = new CreatedState();
        }
    }

    public void confirm() {
        state.confirm(reservation);
        updateState();
    }

    /*
     * public void start() {
     * state.start(reservation);
     * updateState();
     * }
     */
    public void start() {
        System.out.println("🔍 [StateContext.start] Estado antes: " + state.getStateName());
        state.start(reservation);
        updateState();
        System.out.println("🔍 [StateContext.start] Estado después: " + state.getStateName());
    }

    public void complete() {
        state.complete(reservation);
        updateState();
    }

    public void cancel() {
        state.cancel(reservation);
        updateState();
    }

    private void updateState() {
        setStateFromStatus(reservation.getStatus());
    }

    public String getCurrentStateName() {
        return state.getStateName();
    }
}