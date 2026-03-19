package com.busanit501.real_first_project.repository.search;

import com.busanit501.real_first_project.domain.Notice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NoticeSearch {
    // 공지사항 기본 페이징 및 검색
    Page<Notice> searchAll(String[] types, String keyword, Pageable pageable);
}