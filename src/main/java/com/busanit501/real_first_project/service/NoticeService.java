package com.busanit501.real_first_project.service;

import com.busanit501.real_first_project.dto.NoticeDTO;
import com.busanit501.real_first_project.dto.PageRequestDTO;
import com.busanit501.real_first_project.dto.PageResponseDTO;

public interface NoticeService {
    Long register(NoticeDTO noticeDTO);
    NoticeDTO readOne(Long nno);
    void modify(NoticeDTO noticeDTO);
    void remove(Long nno);

    // 공지사항 목록 조회 (페이징/검색 포함)
    PageResponseDTO<NoticeDTO> list(PageRequestDTO pageRequestDTO);
}