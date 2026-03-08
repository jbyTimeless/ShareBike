package com.xyy.ebike.management.api.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ServiceSitesVo {

    /** ID **/
    private Integer id;

    /** 父级ID **/
    private Integer fatherId;

    /** 密码（如果展示可隐藏或加密） **/
    private String psw;

    /** 站点类型 **/
    private Integer siteType;

    /** 站点名称 **/
    private String siteName;

    /** 站点编号 **/
    private String siteNo;

    /** 服务人员联系电话 **/
    private String businessPhone;

    /** 服务人员 **/
    private String businessName;

    /** 营业时间 **/
    private String openingHours;

    /** 营业状态 **/
    private Integer openingStatus;

    /** 评论 **/
    private String remark;

    /** 联系电话 **/
    private String phone;

    /** 联系人 **/
    private String contacts;

    /** 第一张图 **/
    private String imgFirst;

    /** 第二张图 **/
    private String imgSecond;

    /** 第三张图 **/
    private String imgThird;

    /** 地区 **/
    private String area;

    /** 地址 **/
    private String address;

    /** 纬度 **/
    private String lat;

    /** 经度 **/
    private String lng;

    /** 省 **/
    private String province;

    /** 市 **/
    private String city;

    /** 区 **/
    private String district;

    /** 安装数量 **/
    private Integer installNum;

    /** 还需安装数量 **/
    private Integer toBeInstalled;

    /** 已安装数量 **/
    private Integer installed;

    /** 电费金额 **/
    private Integer elecPrice;

    /** 电费付款方式 **/
    private Integer elecPayment;

    /** 电费备注 **/
    private String elecRemark;

    /** 场地费 **/
    private Integer siteRental;

    /** 场地费支付状态 **/
    private Integer siteRentalPayment;

    /** 支付备注 **/
    private String siteRentalRemark;

    /** 银行账户 **/
    private String cardNumber;

    /** 银行名称 **/
    private String bankName;

    /** 银行账户名称 **/
    private String accountName;

    /** 创建人ID **/
    private String createdBy;

    /** 用户拉新费用 **/
    private Integer payForNew;

    /** 用户拉新费用支付方式 **/
    private String payForNewStyle;

    /** 用户拉新费用备注 **/
    private String payNewText;

    /** 合同类型 **/
    private String contractType;

    /** 开始投放时间 **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /** 截止投放时间 **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /** 销售人 **/
    private String sales;

    /** 销售人手机 **/
    private String salesPhone;

    /** 隶属于经销商 **/
    private String distiPath;

    /** 隶属于商户 **/
    private String mchPath;

    /** 更新人 **/
    private String updatedBy;

    /** 多张站点图片 **/
    private String imgUrls;

    /** 用户拉新费用付款周期 **/
    private Integer payForNewPayment;

    /** 换电柜在线开始时间 **/
    private Integer onlineBeginHour;

    /** 换电柜在线结束时间 **/
    private Integer onlineEndHour;

    /** 创建时间 **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /** 更新时间 **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    /** 删除时间 **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 删除人 **/
    private String deletedBy;

    /** 子站点列表 **/
    private List<ServiceSitesVo> children;
}
