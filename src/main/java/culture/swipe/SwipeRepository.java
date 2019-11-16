package culture.swipe;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SwipeRepository {
    private final JdbcTemplate jdbc;

    public SwipeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(String deviceId, int placeId, boolean liked) {
        jdbc.update("insert into swipes (device_id, place_id, liked) values (?, ?, ?) "
                + "on conflict (device_id, place_id) do update set liked = excluded.liked, created_at = now()",
                deviceId, placeId, liked);
    }

    public List<Integer> likedIds(String deviceId) {
        return jdbc.queryForList("select place_id from swipes where device_id = ? and liked order by created_at",
                Integer.class, deviceId);
    }

    public List<Integer> swipedIds(String deviceId) {
        return jdbc.queryForList("select place_id from swipes where device_id = ? order by created_at",
                Integer.class, deviceId);
    }
}
