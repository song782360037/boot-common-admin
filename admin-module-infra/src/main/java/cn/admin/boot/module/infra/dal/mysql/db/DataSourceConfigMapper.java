package cn.admin.boot.module.infra.dal.mysql.db;

import cn.admin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.admin.boot.module.infra.dal.dataobject.db.DataSourceConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源配置 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface DataSourceConfigMapper extends BaseMapperX<DataSourceConfigDO> {
}
