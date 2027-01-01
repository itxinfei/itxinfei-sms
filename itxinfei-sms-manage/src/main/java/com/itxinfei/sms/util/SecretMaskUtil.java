package com.itxinfei.sms.util;

/**
 * 敏感字段（accessKeySecret）回显脱敏工具。
 *
 * <p>列表与详情接口统一把 accessKeySecret 替换为固定掩码 {@link #MASK}，
 * 避免密钥随管理端接口外泄；编辑提交时若原样带回掩码（或留空），
 * 由控制器回填库中原值，避免掩码被写库导致发送鉴权失效。
 *
 * <p>注意：发送服务（itxinfei-sms-api）鉴权用的 accessKeySecret 直接读库，
 * 不经过管理端接口，因此这里的脱敏不影响正常发短信。
 *
 * @author itxinfei（心飞为你飞）
 */
public final class SecretMaskUtil {

    /** 固定掩码：不回显真实长度，避免被用于推断密钥特征 */
    public static final String MASK = "******";

    private SecretMaskUtil() {
    }

    /**
     * 空值原样返回，其余一律替换为固定掩码。
     */
    public static String mask(String secret) {
        return secret == null || secret.isEmpty() ? secret : MASK;
    }

    /**
     * 是否为掩码值或空值：命中表示前端没有提供真实密钥，更新时应保留库中原值。
     */
    public static boolean maskedOrBlank(String secret) {
        return secret == null || secret.trim().isEmpty() || MASK.equals(secret);
    }
}
