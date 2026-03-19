package com.busanit501.real_first_project.repository;

import com.busanit501.real_first_project.domain.Notice;
import com.busanit501.real_first_project.repository.search.NoticeSearch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoticeRepository extends JpaRepository<Notice, Long>, NoticeSearch {
    // JpaRepository: 기본 CRUD 제공
    // NoticeSearch: Querydsl을 이용한 검색 기능 제공
}