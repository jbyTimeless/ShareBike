package com.xyy.ebike.management.domain.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:52
 * @Description: des
 */
@Data
public class NoticeEntity {

    private Long id;

    private String title;

    private String content;

    private Integer izNew;

    private String publisher;

    private LocalDateTime publishTime;

}
