package fun.fengwk.automapper.processor.orderby;

import fun.fengwk.automapper.annotation.AutoMapper;
import fun.fengwk.automapper.annotation.DBType;
import fun.fengwk.automapper.annotation.MethodExpr;

import java.util.List;

/**
 * @author fengwk
 */
@AutoMapper(dbType = DBType.SQL92)
public interface OrderBySql92Mapper {

    List<OrderByDemoDO> findAllOrderByCreateTime();

    List<OrderByDemoDO> findAllOrderByCreateTimeAndIdDesc();

    List<OrderByDemoDO> findAllOrderBySomeField();

    @MethodExpr("findAllOrderByCreateTime")
    List<OrderByDemoDO> listByCreateTime();
}
