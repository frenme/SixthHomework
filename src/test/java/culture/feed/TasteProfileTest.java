package culture.feed;

import culture.place.Place;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertTrue;

public class TasteProfileTest {
    private Place place(int id, String category, String tags, int popularity) {
        return new Place(id, "p" + id, "Moscow", category, tags, "d", 55.0, 37.0, 60, popularity);
    }

    @Test
    public void likedCategoryScoresHigher() {
        TasteProfile taste = TasteProfile.of(Arrays.asList(place(1, "museum", "art,painting", 50)));
        double museum = taste.score(place(2, "museum", "art,history", 50));
        double park = taste.score(place(3, "park", "nature,walk", 80));
        assertTrue(museum > park);
    }

    @Test
    public void emptyProfileUsesPopularity() {
        TasteProfile taste = TasteProfile.of(Collections.<Place>emptyList());
        assertTrue(taste.score(place(1, "park", "nature", 90)) > taste.score(place(2, "museum", "art", 40)));
    }
}
