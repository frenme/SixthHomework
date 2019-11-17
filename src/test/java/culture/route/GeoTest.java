package culture.route;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GeoTest {
    @Test
    public void closePlaces() {
        double d = Geo.meters(55.7539, 37.6208, 55.7525, 37.6231);
        assertTrue(d > 180 && d < 240);
    }

    @Test
    public void farCities() {
        double d = Geo.meters(55.7539, 37.6208, 59.9398, 30.3146);
        assertTrue(d > 620000 && d < 650000);
    }

    @Test
    public void walkMinutesRoundUp() {
        assertEquals(0, Geo.walkMinutes(0));
        assertEquals(1, Geo.walkMinutes(10));
        assertEquals(10, Geo.walkMinutes(800));
        assertEquals(11, Geo.walkMinutes(801));
    }
}
