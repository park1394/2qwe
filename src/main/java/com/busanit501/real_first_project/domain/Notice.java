package com.busanit501.real_first_project.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Notice extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long nno; // 공지사항 번호

    @Column(length = 500, nullable = false)
    private String title;

    @Column(length = 2000, nullable = false)
    private String content;

    @Column(length = 50, nullable = false)
    private String writer;

    // 조회수 (초기값 0)
    @Builder.Default
    private int visitCount = 0;

    // 상단 고정 여부 (이미지에서 보신 [공지] 빨간 글씨 처리를 위해 사용)
    private boolean topFixed;

    // 수정을 위한 메서드 (사용자님의 Board 클래스 형식을 따름)
    public void change(String title, String content, boolean topFixed) {
        this.title = title;
        this.content = content;
        this.topFixed = topFixed;
    }
}