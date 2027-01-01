package com.itxinfei.sms.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/**
 * 口令工具：SHA-256(salt + ':' + 明文)。
 *
 * <p>不引入额外加密库，盐值每账号随机，数据库只存哈希，避免明文与可反推形式落库。</p>
 */
public final class PasswordUtil {

    private PasswordUtil() {
    }

    /** 随机盐（32 位十六进制）。 */
    public static String randomSalt() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /** 计算加盐哈希（小写十六进制）。 */
    public static String hash(String rawPassword, String salt) {
        if (rawPassword == null) {
            throw new IllegalArgumentException("口令不能为空");
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest((salt + ":" + rawPassword).getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) {
                sb.append(Character.forDigit((b >> 4) & 0xF, 16));
                sb.append(Character.forDigit(b & 0xF, 16));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("当前环境不支持 SHA-256", e);
        }
    }

    /** 校验明文与哈希是否一致。 */
    public static boolean matches(String rawPassword, String salt, String hashed) {
        if (rawPassword == null || salt == null || hashed == null) {
            return false;
        }
        return hash(rawPassword, salt).equalsIgnoreCase(hashed);
    }
}
