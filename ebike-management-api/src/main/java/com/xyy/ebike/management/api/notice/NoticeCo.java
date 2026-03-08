package com.xyy.ebike.management.api.notice;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/16/17:30
 * @Description: des
 */
@Data
public class NoticeCo {

    private Long id;

    private String title;

    private String content;

    private Integer izNew;

    private String publisher;

    private LocalDateTime publishTime;
}
