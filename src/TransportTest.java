import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TransportTest {

    private final Transport transport = new Transport();

    @Test
    void testT1() {
        // transport gratuit
        assertEquals(0, transport.calculeazaPret(30, false, false, new double[]{2, 4}));
    }

    @Test
    void testT2() {
        // taxa express
        assertEquals(25, transport.calculeazaPret(80, true, false, new double[]{1, 3, 4}));
    }

    @Test
    void testT3() {
        // taxa pentru distanta > 100
        assertEquals(30, transport.calculeazaPret(120, false, true, new double[]{2, 4}));
    }

    @Test
    void testT4() {
        // taxa pentru greutate depasita per produs
        assertEquals(40, transport.calculeazaPret(30, false, false, new double[]{3, 10}));
    }

    @Test
    void testT5() {
        // taxa distanta + express
        assertEquals(55, transport.calculeazaPret(120, true, false, new double[]{2, 4}));
    }

    @Test
    void testT6() {
        // taxa express + greutate
        assertEquals(65, transport.calculeazaPret(80, true, false, new double[]{2, 10}));
    }

    @Test
    void testT7() {
        // taxa distanta + greutate
        assertEquals(70, transport.calculeazaPret(120, false, false, new double[]{5, 10}));
    }

    @Test
    void testT8() {
        // toate taxele aplicate
        assertEquals(95, transport.calculeazaPret(120, true, false, new double[]{4, 10}));
    }

    @Test
    void testT9() {
        // condition coverage pentru distance > 50 = false
        assertEquals(0, transport.calculeazaPret(30, true, false, new double[]{1, 4}));
    }

    @Test
    void testT10() {
        // mc/dc coverage pentru !premium = false iar express si greutate true
        assertEquals(30, transport.calculeazaPret(120, true, true, new double[]{6, 10}));
    }
}