package org.research.testdesign.epbva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaginationServiceTest {
    private final PaginationService service = new PaginationService();

    @Test
    void testDefaults() {
        var res = service.resolvePagination(null, null);
        assertEquals(0, res.page());
        assertEquals(20, res.size());
    }

    @Test
    void testValidBoundaries() {
        var min = service.resolvePagination(0, 1);
        assertEquals(0, min.page());
        assertEquals(1, min.size());

        var max = service.resolvePagination(5, 100);
        assertEquals(5, max.page());
        assertEquals(100, max.size());
    }

    @Test
    void testInvalidPageBelowZero() {
        assertThrows(IllegalArgumentException.class, () -> service.resolvePagination(-1, 20));
    }

    @Test
    void testInvalidSizeZeroOrNegative() {
        assertThrows(IllegalArgumentException.class, () -> service.resolvePagination(0, 0));
    }

    @Test
    void testInvalidSizeAboveMax() {
        assertThrows(IllegalArgumentException.class, () -> service.resolvePagination(0, 101));
    }
}
