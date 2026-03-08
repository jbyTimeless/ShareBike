package com.xyy.ebike.management.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ServiceSitesCmd {

    private Integer id;
    private Integer fatherId;
    private String psw;
    private Integer siteType;
    private String siteName;
    private String siteNo;
    private String businessPhone;
    private String businessName;
    private String openingHours;
    private Integer openingStatus;
    private String remark;
    private String phone;
    private String contacts;
    private String imgFirst;
    private String imgSecond;
    private String imgThird;
    private String area;
    private String address;
    private String lat;
    private String lng;
    private String province;
    private String city;
    private String district;
    private Integer installNum;
    private Integer toBeInstalled;
    private Integer installed;
    private Integer elecPrice;
    private Integer elecPayment;
    private String elecRemark;
    private Integer siteRental;
    private Integer siteRentalPayment;
    private String siteRentalRemark;
    private String cardNumber;
    private String bankName;
    private String accountName;
    private String createdBy;
    private Integer payForNew;
    private String payForNewStyle;
    private String payNewText;
    private String contractType;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    private String sales;
    private String salesPhone;
    private String distiPath;
    private String mchPath;
    private String updatedBy;
    private List<String> imgUrlList;
    private Integer payForNewPayment;
    private Integer onlineBeginHour;
    private Integer onlineEndHour;
    private String deletedBy;
}
