package org.research.testdesign.hybrid;

public class FlightReservationService {
    public enum BookingStatus { HOLD, CONFIRMED, CHECKED_IN, CANCELLED }
    public enum CabinClass { ECONOMY, BUSINESS, FIRST }
    public enum ReservationOutcome { SUCCESS, FLIGHT_FULL, INVALID_SEAT_COUNT, INVALID_STATUS, CANCELLED_WITH_REFUND, CANCELLED_NO_REFUND }

    public record ReservationResult(ReservationOutcome outcome, double chargedPrice, BookingStatus status) {}

    public static final int MIN_SEATS = 1;
    public static final int MAX_SEATS_PER_BOOKING = 9;

    private BookingStatus status = BookingStatus.HOLD;
    private int availableSeats;

    public FlightReservationService(int initialAvailableSeats) {
        this.availableSeats = initialAvailableSeats;
    }

    public ReservationResult book(int seatsRequested, CabinClass cabin, boolean isEliteMember, int daysBeforeDeparture) {
        if (status != BookingStatus.HOLD) {
            return new ReservationResult(ReservationOutcome.INVALID_STATUS, 0.0, status);
        }
        if (seatsRequested < MIN_SEATS || seatsRequested > MAX_SEATS_PER_BOOKING) {
            return new ReservationResult(ReservationOutcome.INVALID_SEAT_COUNT, 0.0, status);
        }
        if (seatsRequested > availableSeats) {
            return new ReservationResult(ReservationOutcome.FLIGHT_FULL, 0.0, status);
        }

        double baseFare = switch (cabin) {
            case ECONOMY -> 200.0;
            case BUSINESS -> 600.0;
            case FIRST -> 1200.0;
        };

        double discount = (isEliteMember ? 0.20 : 0.0) + (daysBeforeDeparture >= 14 ? 0.10 : 0.0);
        double totalPrice = seatsRequested * baseFare * (1.0 - discount);

        availableSeats -= seatsRequested;
        status = BookingStatus.CONFIRMED;
        return new ReservationResult(ReservationOutcome.SUCCESS, totalPrice, status);
    }

    public ReservationResult checkIn() {
        if (status != BookingStatus.CONFIRMED) {
            return new ReservationResult(ReservationOutcome.INVALID_STATUS, 0.0, status);
        }
        status = BookingStatus.CHECKED_IN;
        return new ReservationResult(ReservationOutcome.SUCCESS, 0.0, status);
    }

    public ReservationResult cancel(int daysBeforeDeparture, int seatsToReturn) {
        if (status != BookingStatus.CONFIRMED && status != BookingStatus.HOLD) {
            return new ReservationResult(ReservationOutcome.INVALID_STATUS, 0.0, status);
        }
        availableSeats += seatsToReturn;
        status = BookingStatus.CANCELLED;
        if (daysBeforeDeparture >= 7) {
            return new ReservationResult(ReservationOutcome.CANCELLED_WITH_REFUND, 0.0, status);
        } else {
            return new ReservationResult(ReservationOutcome.CANCELLED_NO_REFUND, 0.0, status);
        }
    }

    public BookingStatus getStatus() { return status; }
    public int getAvailableSeats() { return availableSeats; }
}
