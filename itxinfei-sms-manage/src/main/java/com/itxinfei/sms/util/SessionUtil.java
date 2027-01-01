package com.itxinfei.sms.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * 会话工具：基于 Redis 的登录态存取。
 *
 * <p>key：sms:login:session:{token}，value：用户ID。token 为 UUID，等价于一次性随机口令，
 * 泄露后可按 key 精确注销。TTL 每次校验时顺延（滑动过期）。</p>
 */
@Component
public class SessionUtil {

    private static final String KEY_PREFIX = "sms:login:session:";
    /** 默认会话有效期 7 天 */
    public static final long DEFAULT_TTL_DAYS = 7L;

    private final RedisTemplate redisTemplate;
    private final long ttlDays;

    public SessionUtil(RedisTemplate redisTemplate,
                       @Value("${sms.auth.ttl-days:7}") long ttlDays) {
        this.redisTemplate = redisTemplate;
        this.ttlDays = ttlDays;
    }

    /** 创建会话，返回 token。 */
    public String createSession(String userId) {
        String token = UUID.randomUUID().toString().replace("-", "");
        redisTemplate.opsForValue().set(KEY_PREFIX + token, userId, ttlDays, TimeUnit.DAYS);
        return token;
    }

    /** 校验并续期；有效返回用户ID，无效返回 null。 */
    public String validateAndRefresh(String token) {
        if (token == null || token.isEmpty()) {
            return null;
        }
        Object userId = redisTemplate.opsForValue().get(KEY_PREFIX + token);
        if (userId == null) {
            return null;
        }
        redisTemplate.expire(KEY_PREFIX + token, ttlDays, TimeUnit.DAYS);
        return userId.toString();
    }

    /** 注销。 */
    public void removeSession(String token) {
        if (token != null && !token.isEmpty()) {
            redisTemplate.delete(KEY_PREFIX + token);
        }
    }
}
