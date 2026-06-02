package com.mybatisflex.core.update;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.util.LambdaGetter;

/**
 * @Description: 返回属性接口
 * @Author: shaolong
 * @CreateDate: 2026/5/28 下午6:18
 *
 */
public interface PropertyReturning<R> {


    /**
     * 返回字段对应参数值。
     *
     * @param property    字段名
     */
    default <V> R returning(String property) {
        return returning(property);
    }

    /**
     * 返回字段对应参数值。
     *
     * @param property    字段名
     */
    default <V> R returning(QueryColumn property) {
        return returning(property);
    }


    /**
     * 返回字段对应参数值。
     *
     * @param property    字段名
     */
    default <T, V> R returning(LambdaGetter<T> property) {
        return returning(property);
    }


    /**
     * 返回字段对应原生值。
     *
     * @param property    字段名
     */
    default <V> R returningRaw(String property) {
        return returningRaw(property);
    }

    /**
     * 返回字段对应原生值。
     *
     * @param property    字段名
     */
    default <V> R returningRaw(QueryColumn property) {
        return returningRaw(property);
    }

    /**
     * 返回字段对应原生值。
     *
     * @param property    字段名
     */
    default <T> R returningtRaw(LambdaGetter<T> property) {
        return returningRaw(property);
    }

    /**
     * 返回字段对应原生值。
     *
     * @param property    字段名
     */
    default <T, V> R returningRaw(LambdaGetter<T> property) {
        return returningRaw(property);
    }
}
