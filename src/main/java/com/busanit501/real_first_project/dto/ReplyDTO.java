package com.busanit501.real_first_project.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReplyDTO {
    private Long rno;
    private Long ino; // Inquiry 번호
    private String replyText;
    private String replier;
    private LocalDateTime regDate;
}