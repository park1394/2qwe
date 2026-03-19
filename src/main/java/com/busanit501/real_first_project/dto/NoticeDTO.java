package com.busanit501.real_first_project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NoticeDTO {
    private Long nno;
    private String title;
    private String content;
    private String writer;
    private int visitCount;
    private boolean topFixed; // 이 필드가 있어야 서비스의 빨간 줄이 사라집니다!
    private LocalDateTime regDate;
    private LocalDateTime modDate;
}