package org.research.testdesign.hybrid;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlightReservationServiceTest {
    @Test
    void testBookingSuccessWithDiscountsAndCheckIn() {
        var flight = new FlightReservationService(20);
        // 2 business seats (2 * 600 = 1200), elite member (-20%), 15 days advance (-10%) -> 30% discount -> $840
        var book = flight.book(2, FlightReservationService.CabinClass.BUSINESS, true, 15);
        assertEquals(FlightReservationService.ReservationOutcome.SUCCESS, book.outcome());
        assertEquals(840.0, book.chargedPrice());
        assertEquals(FlightReservationService.BookingStatus.CONFIRMED, book.status());
        assertEquals(18, flight.getAvailableSeats());

        var checkin = flight.checkIn();
        assertEquals(FlightReservationService.ReservationOutcome.SUCCESS, checkin.outcome());
        assertEquals(FlightReservationService.BookingStatus.CHECKED_IN, checkin.status());
    }

    @Test
    void testBoundarySeatsAndFlightFull() {
        var flight = new FlightReservationService(5);
        assertEquals(FlightReservationService.ReservationOutcome.INVALID_SEAT_COUNT,
                flight.book(0, FlightReservationService.CabinClass.ECONOMY, false, 5).outcome());
        assertEquals(FlightReservationService.ReservationOutcome.INVALID_SEAT_COUNT,
                flight.book(10, FlightReservationService.CabinClass.ECONOMY, false, 5).outcome());
        assertEquals(FlightReservationService.ReservationOutcome.FLIGHT_FULL,
                flight.book(6, FlightReservationService.CabinClass.ECONOMY, false, 5).outcome());
    }

    @Test
    void testCancellationPolicy() {
        var flight = new FlightReservationService(10);
        flight.book(2, FlightReservationService.CabinClass.ECONOMY, false, 20);

        var cancelRefund = flight.cancel(10, 2);
        assertEquals(FlightReservationService.ReservationOutcome.CANCELLED_WITH_REFUND, cancelRefund.outcome());
        assertEquals(10, flight.getAvailableSeats());

        var flight2 = new FlightReservationService(10);
        flight2.book(2, FlightReservationService.CabinClass.ECONOMY, false, 5);
        var cancelNoRefund = flight2.cancel(3, 2);
        assertEquals(FlightReservationService.ReservationOutcome.CANCELLED_NO_REFUND, cancelNoRefund.outcome());
    }
}
