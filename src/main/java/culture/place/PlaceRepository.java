package culture.place;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
public class PlaceRepository {
    private static final RowMapper<Place> MAPPER = (rs, n) -> new Place(
            rs.getInt("id"),
            rs.getString("title"),
            rs.getString("city"),
            rs.getString("category"),
            rs.getString("tags"),
            rs.getString("description"),
            rs.getDouble("lat"),
            rs.getDouble("lon"),
            rs.getInt("visit_minutes"),
            rs.getInt("popularity"));

    private final JdbcTemplate jdbc;

    public PlaceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Place> findAll() {
        return jdbc.query("select * from places order by id", MAPPER);
    }

    public List<Place> findByCity(String city) {
        return jdbc.query("select * from places where lower(city) = lower(?) order by popularity desc, id", MAPPER, city);
    }

    public Optional<Place> findById(int id) {
        List<Place> list = jdbc.query("select * from places where id = ?", MAPPER, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    public List<Place> findByIds(Collection<Integer> ids) {
        if (ids.isEmpty()) {
            return Collections.emptyList();
        }
        StringBuilder marks = new StringBuilder();
        for (int i = 0; i < ids.size(); i++) {
            if (i > 0) {
                marks.append(",");
            }
            marks.append("?");
        }
        return jdbc.query("select * from places where id in (" + marks + ") order by id", MAPPER, ids.toArray());
    }
}
