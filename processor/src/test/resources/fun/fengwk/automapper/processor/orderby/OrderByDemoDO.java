package fun.fengwk.automapper.processor.orderby;

import fun.fengwk.automapper.annotation.FieldName;

import java.util.Date;

/**
 * @author fengwk
 */
public class OrderByDemoDO {

    private Long id;

    @FieldName("gmt_create")
    private Date createTime;

    private String userAddress;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }
}
