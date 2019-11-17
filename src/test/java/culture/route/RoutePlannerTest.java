package culture.route;

import culture.place.Place;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RoutePlannerTest {
    private Place at(int id, double lon, int visit) {
        return new Place(id, "p" + id, "Moscow", "museum", "art", "d", 55.0, lon, visit, 50);
    }

    @Test
    public void ordersByNearest() {
        Place a = at(1, 37.0, 60);
        Place b = at(2, 37.01, 60);
        Place c = at(3, 37.02, 60);
        assertEquals(Arrays.asList(a, b, c), RoutePlanner.order(Arrays.asList(a, c, b), a));
    }

    @Test
    public void startsFromFarEndWithoutLocation() {
        Place a = at(1, 37.0, 60);
        Place b = at(2, 37.01, 60);
        Place c = at(3, 37.03, 60);
        assertEquals(c, RoutePlanner.pickStart(Arrays.asList(a, b, c), null, null));
    }

    @Test
    public void startsNearUserLocation() {
        Place a = at(1, 37.0, 60);
        Place b = at(2, 37.01, 60);
        Place c = at(3, 37.03, 60);
        assertEquals(a, RoutePlanner.pickStart(Arrays.asList(c, b, a), 55.0, 36.99));
    }

    @Test
    public void dropsStopsOverBudget() {
        Place a = at(1, 37.0, 60);
        Place b = at(2, 37.01, 60);
        Place c = at(3, 37.02, 60);
        RouteResponse r = RoutePlanner.plan(Arrays.asList(a, b, c), 150, null, null);
        assertEquals(2, r.getStops().size());
        assertEquals(1, r.getSkipped().size());
        assertEquals(128, r.getTotalMinutes());
        assertEquals(8, r.getWalkMinutes());
    }

    @Test
    public void keepsFirstStopEvenIfLong() {
        RouteResponse r = RoutePlanner.plan(Arrays.asList(at(1, 37.0, 300)), 60, null, null);
        assertEquals(1, r.getStops().size());
        assertEquals(300, r.getTotalMinutes());
    }

    @Test
    public void emptyStaysEmpty() {
        assertTrue(RoutePlanner.plan(Collections.<Place>emptyList(), 60, null, null).getStops().isEmpty());
    }
}
