package com.itxinfei.sms.tools.database.mybatis.conditions.query;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;

import java.util.Collection;

/**
 * 空值自动跳过的 Lambda 条件构造器。
 *
 * <p>与 MyBatis-Plus 原生 LambdaQueryWrapper 的区别：值为 null、空串、空集合时该条件不参与拼接，
 * 省去业务代码里成片的 if 判断。</p>
 *
 * @param <T> 实体类型
 */
public class LbqWrapper<T> extends LambdaQueryWrapper<T> {

    private static final long serialVersionUID = 1L;

    public LbqWrapper() {
        super();
    }

    public LbqWrapper(T entity) {
        super(entity);
    }

    private static boolean present(Object value) {
        if (value == null) {
            return false;
        }
        if (value instanceof CharSequence) {
            return ((CharSequence) value).toString().trim().length() > 0;
        }
        if (value instanceof Collection) {
            return !((Collection<?>) value).isEmpty();
        }
        return true;
    }

    @Override
    public LbqWrapper<T> eq(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.eq(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> ne(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.ne(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> ge(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.ge(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> gt(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.gt(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> le(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.le(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> lt(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.lt(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> like(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.like(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> notLike(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.notLike(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> likeLeft(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.likeLeft(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> likeRight(SFunction<T, ?> column, Object val) {
        if (present(val)) {
            super.likeRight(column, val);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> in(SFunction<T, ?> column, Collection<?> coll) {
        if (present(coll)) {
            super.in(column, coll);
        }
        return this;
    }

    @Override
    public LbqWrapper<T> notIn(SFunction<T, ?> column, Collection<?> coll) {
        if (present(coll)) {
            super.notIn(column, coll);
        }
        return this;
    }

    public LbqWrapper<T> between(SFunction<T, ?> column, Object val1, Object val2) {
        if (present(val1) && present(val2)) {
            super.between(column, val1, val2);
        }
        return this;
    }
}