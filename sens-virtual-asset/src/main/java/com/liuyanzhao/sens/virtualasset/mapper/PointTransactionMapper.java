package com.liuyanzhao.sens.virtualasset.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.liuyanzhao.sens.virtualasset.entity.PointTransaction;
import org.apache.ibatis.annotations.Mapper;

/**
 * 积分交易记录Mapper
 * @author 言曌
 * @date 2023-05-03
 */
@Mapper
public interface PointTransactionMapper extends BaseMapper<PointTransaction> {
}
