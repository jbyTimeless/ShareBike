package com.xyy.ebike.management.api.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("service_sites")
public class ServiceSitesDO{

    /** ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /** 父级ID */
    @TableField("father_id")
    private Integer fatherId;

    /** 密码 */
    @TableField("psw")
    private String psw;

    /** 站点类型（0=小区，1=商圈广场，2=普通车行，3=配送站点，4=其他商铺，5=租车公司） */
    @TableField("site_type")
    private Integer siteType;

    /** 站点名称 */
    @TableField("site_name")
    private String siteName;

    /** 站点编号 */
    @TableField("site_no")
    private String siteNo;

    /** 服务人员联系电话 */
    @TableField("business_phone")
    private String businessPhone;

    /** 服务人员 */
    @TableField("business_name")
    private String businessName;

    /** 营业时间 */
    @TableField("opening_hours")
    private String openingHours;

    /** 营业状态 */
    @TableField("opening_status")
    private Integer openingStatus;

    /** 评论 */
    @TableField("remark")
    private String remark;

    /** 联系电话 */
    @TableField("phone")
    private String phone;

    /** 联系人 */
    @TableField("contacts")
    private String contacts;

    /** 第一张图 */
    @TableField("img_first")
    private String imgFirst;

    /** 第二张图 */
    @TableField("img_second")
    private String imgSecond;

    /** 第三张图 */
    @TableField("img_third")
    private String imgThird;

    /** 地区 */
    @TableField("area")
    private String area;

    /** 地址 */
    @TableField("address")
    private String address;

    /** 纬度 */
    @TableField("lat")
    private String lat;

    /** 经度 */
    @TableField("lng")
    private String lng;

    /** 创建日期 */
    @TableField("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /** 更新日期 */
    @TableField("updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    /** 省 */
    @TableField("province")
    private String province;

    /** 市 */
    @TableField("city")
    private String city;

    /** 区 */
    @TableField("district")
    private String district;

    /** 安装数量 */
    @TableField("install_num")
    private Integer installNum;

    /** 还需安装数量 */
    @TableField("to_be_installed")
    private Integer toBeInstalled;

    /** 已安装数量 */
    @TableField("installed")
    private Integer installed;

    /** 电费金额 */
    @TableField("elec_price")
    private Integer elecPrice;

    /** 电费付款方式 */
    @TableField("elec_payment")
    private Integer elecPayment;

    /** 电费备注 */
    @TableField("elec_remark")
    private String elecRemark;

    /** 场地费 */
    @TableField("site_rental")
    private Integer siteRental;

    /** 场地费支付状态 */
    @TableField("site_rental_payment")
    private Integer siteRentalPayment;

    /** 支付备注 */
    @TableField("site_rental_remark")
    private String siteRentalRemark;

    /** 银行账户 */
    @TableField("card_number")
    private String cardNumber;

    /** 银行名称 */
    @TableField("bank_name")
    private String bankName;

    /** 银行账户名称 */
    @TableField("account_name")
    private String accountName;

    /** 业务ID */
    @TableField("created_by")
    private String createdBy;

    /** 用户拉新费用 */
    @TableField("pay_for_new")
    private Integer payForNew;

    /** 用户拉新费用支付方式 */
    @TableField("pay_for_new_style")
    private String payForNewStyle;

    /** 用户拉新费用备注 */
    @TableField("pay_new_text")
    private String payNewText;

    /** 合同类型：对公；对私 */
    @TableField("contract_type")
    private String contractType;

    /** 开始投放时间 */
    @TableField("start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /** 截止投放时间 */
    @TableField("end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /** 销售人 */
    @TableField("sales")
    private String sales;

    /** 销售人手机 */
    @TableField("sales_phone")
    private String salesPhone;

    /** 删除时间 */
    @TableField("deleted_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 删除人员 */
    @TableField("deleted_by")
    private String deletedBy;

    /** 隶属于某个经销商 */
    @TableField("disti_path")
    private String distiPath;

    /** 隶属于某个商户 */
    @TableField("mch_path")
    private String mchPath;

    /** 操作更新的人员信息 */
    @TableField("updated_by")
    private String updatedBy;

    /** 站点图片（最多9张） */
    @TableField("img_urls")
    private String imgUrls;

    /** 用户拉新费用付款周期 (1=月付，2=季付，3=半年付，4=年付) */
    @TableField("pay_for_new_payment")
    private Integer payForNewPayment;

    /** 换电柜在线开始时间 */
    @TableField("online_begin_hour")
    private Integer onlineBeginHour;

    /** 换电柜在线结束时间 */
    @TableField("online_end_hour")
    private Integer onlineEndHour;
}
