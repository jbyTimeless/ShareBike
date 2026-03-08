package com.xyy.ebike.management.infrastructure.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: Tian Yu
 * @Date: 2022/09/17/11:10
 * @Description: des
 */
@Data
public class NoticeDto {

    private Long id;

    private String title;

    private String content;

    private String publisher;

    private LocalDateTime publishTime;
}
