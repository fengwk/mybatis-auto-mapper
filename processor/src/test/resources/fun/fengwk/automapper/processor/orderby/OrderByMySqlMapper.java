package fun.fengwk.automapper.processor.orderby;

import fun.fengwk.automapper.annotation.AutoMapper;
import fun.fengwk.automapper.annotation.MethodExpr;

import java.util.List;

/**
 * @author fengwk
 */
@AutoMapper
public interface OrderByMySqlMapper {

    List<OrderByDemoDO> findAllOrderByCreateTime();

    List<OrderByDemoDO> findAllOrderByCreateTimeAndIdDesc();

    List<OrderByDemoDO> findAllOrderBySomeField();

    @MethodExpr("findAllOrderByCreateTime")
    List<OrderByDemoDO> listByCreateTime();
}
