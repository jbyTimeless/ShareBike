package com.xyy.ebike.management.infrastructure.config.mybatisplus.utils;

import com.baomidou.mybatisplus.core.metadata.TableFieldInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.core.toolkit.sql.SqlScriptUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.joining;

/**
 * 逻辑删除自动填充工具类
 *
 * @author wxd
 * @2021年11月11日20:20:10
 */
public class MybatisFillUtils {

    /**
     * 获取添加注解的字段集合
     *
     * @param tableInfo
     * @return
     */
    private static List<TableFieldInfo> getFillFieldInfoList(TableInfo tableInfo) {
        return tableInfo.getFieldList().stream()
                .filter(i -> i.isWithUpdateFill() || i.isLogicDelete())
                .collect(Collectors.toList());
    }

    public static String sqlSet(boolean ew, TableInfo table, boolean judgeAliasNull, final String alias, final String prefix) {
        List<TableFieldInfo> list = getFillFieldInfoList(table);
        String sqlScript = getLoginDeleteSqlSet(prefix, list);
        if (judgeAliasNull) {
            sqlScript = SqlScriptUtils.convertIf(sqlScript, String.format("%s != null", alias), true);
        }
        if (ew) {
            sqlScript += Constants.NEWLINE;
            sqlScript += convertIfEwParam(Constants.U_WRAPPER_SQL_SET, false);
        }
        sqlScript = SqlScriptUtils.convertSet(sqlScript);
        return sqlScript;
    }

    public static String convertIfEwParam(final String param, final boolean newLine) {
        return SqlScriptUtils.convertIf(SqlScriptUtils.unSafeParam(param),
                String.format("%s != null and %s != null", Constants.WRAPPER, param), newLine);
    }

    public static String getLoginDeleteSqlSet(final String prefix, List<TableFieldInfo> fieldList) {
        final String newPrefix = prefix == null ? Constants.EMPTY : prefix;
        return fieldList.stream().map(i -> i.getSqlSet(newPrefix)).filter(Objects::nonNull).collect(joining(Constants.NEWLINE));
    }
}
