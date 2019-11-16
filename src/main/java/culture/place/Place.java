package culture.place;

import java.util.ArrayList;
import java.util.List;

public class Place {
    private final int id;
    private final String title;
    private final String city;
    private final String category;
    private final List<String> tags;
    private final String description;
    private final double lat;
    private final double lon;
    private final int visitMinutes;
    private final int popularity;

    public Place(int id, String title, String city, String category, String tags, String description,
                 double lat, double lon, int visitMinutes, int popularity) {
        this.id = id;
        this.title = title;
        this.city = city;
        this.category = category;
        this.tags = new ArrayList<>();
        for (String t : tags.split(",")) {
            String s = t.trim();
            if (!s.isEmpty()) {
                this.tags.add(s);
            }
        }
        this.description = description;
        this.lat = lat;
        this.lon = lon;
        this.visitMinutes = visitMinutes;
        this.popularity = popularity;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCity() {
        return city;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getDescription() {
        return description;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

    public int getVisitMinutes() {
        return visitMinutes;
    }

    public int getPopularity() {
        return popularity;
    }
}
