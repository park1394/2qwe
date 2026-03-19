package com.busanit501.real_first_project.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InquiryListReplyCountDTO {
    private Long ino;
    private String title;
    private String writer;
    private LocalDateTime regDate;
    private boolean secret;
    private boolean answered;
    private Long replyCount; // as("replyCount")와 일치해야 함
}