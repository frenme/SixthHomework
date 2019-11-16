package culture.swipe;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Component
public class SeenStore {
    private final StringRedisTemplate redis;

    public SeenStore(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public void add(String deviceId, int placeId) {
        String key = key(deviceId);
        redis.opsForSet().add(key, String.valueOf(placeId));
        redis.expire(key, 7, TimeUnit.DAYS);
    }

    public void addAll(String deviceId, Collection<Integer> ids) {
        for (Integer id : ids) {
            add(deviceId, id);
        }
    }

    public Set<Integer> ids(String deviceId) {
        Set<String> raw = redis.opsForSet().members(key(deviceId));
        Set<Integer> out = new HashSet<>();
        if (raw != null) {
            for (String s : raw) {
                out.add(Integer.parseInt(s));
            }
        }
        return out;
    }

    private String key(String deviceId) {
        return "seen:" + deviceId;
    }
}
