package com.xyy.ebike.management.infrastructure.config.mybatisplus.injector;

import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.injector.DefaultSqlInjector;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.extension.injector.methods.InsertBatchSomeColumn;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.injector.LogicDeleteInjector.LogicDeleteByWrapperInjector;
import com.xyy.ebike.management.infrastructure.config.mybatisplus.injector.updateBatch.UpdateBatchWrapperInjector;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

/**
 * 逻辑删除自动填充
 *
 * @author wxd
 * @date 2021年11月11日20:20:10
 */
@Component
public class MybatisInjector extends DefaultSqlInjector {

    @Override
    public List<AbstractMethod> getMethodList(Class<?> mapperClass, TableInfo tableInfo) {
        //重写的注入要先于父类的注入，否则会导致注入失败
        List<AbstractMethod> list = new LinkedList<>();
        list.add(new LogicDeleteByWrapperInjector());
        // 批量插入过滤字段
        list.add(new InsertBatchSomeColumn(tableFieldInfo -> !tableFieldInfo.isLogicDelete() && !tableFieldInfo.isVersion()));
        // 批量更新
        list.add(new UpdateBatchWrapperInjector());
        list.addAll(super.getMethodList(mapperClass, tableInfo));
        return list;
    }

}
