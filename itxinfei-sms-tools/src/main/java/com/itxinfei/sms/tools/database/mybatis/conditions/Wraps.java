package com.itxinfei.sms.tools.database.mybatis.conditions;

import com.itxinfei.sms.tools.database.mybatis.conditions.query.LbqWrapper;

/**
 * 条件构造器工厂。
 */
public final class Wraps {

    private Wraps() {
    }

    /** 空条件构造器。 */
    public static <T> LbqWrapper<T> lbQ() {
        return new LbqWrapper<>();
    }

    /** 以实体非空字段作为等值条件的构造器。 */
    public static <T> LbqWrapper<T> lbQ(T entity) {
        return new LbqWrapper<>(entity);
    }
}