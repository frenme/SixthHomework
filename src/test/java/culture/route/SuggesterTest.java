package culture.route;

import culture.place.Place;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SuggesterTest {
    private final Place hermitage = new Place(1, "Hermitage", "Saint Petersburg", "museum", "art,history,painting",
            "d", 59.94, 30.31, 120, 90);
    private final Place russian = new Place(2, "Russian Museum", "Saint Petersburg", "museum", "art,painting,russian",
            "d", 59.938, 30.332, 120, 80);
    private final Place garden = new Place(3, "Summer Garden", "Saint Petersburg", "park", "nature,walk,history",
            "d", 59.944, 30.336, 60, 80);

    @Test
    public void picksSimilarPlaceFirst() {
        List<Suggestion> out = Suggester.suggest(Arrays.asList(hermitage), Arrays.asList(garden, russian), 1);
        assertEquals(1, out.size());
        assertEquals("Russian Museum", out.get(0).getPlace().getTitle());
        assertEquals("Hermitage", out.get(0).getBecause());
    }

    @Test
    public void noLikesNoSuggestions() {
        assertTrue(Suggester.suggest(Collections.<Place>emptyList(), Arrays.asList(garden), 3).isEmpty());
    }
}
