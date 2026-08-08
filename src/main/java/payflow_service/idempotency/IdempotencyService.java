package payflow_service.idempotency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class IdempotencyService {

    private static final String PREFIX = "payment:";

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public boolean isDuplicate(String key) {
        return Boolean.TRUE.equals(
                redisTemplate.hasKey(PREFIX + key));
    }

    public void save(String key) {
        redisTemplate.opsForValue().set(
                PREFIX + key,
                "processed",
                Duration.ofMinutes(10)); // TTL
    }
}
