package com.busanit501.real_first_project.service;

import com.busanit501.real_first_project.dto.InquiryDTO;
import com.busanit501.real_first_project.dto.InquiryListReplyCountDTO;
import com.busanit501.real_first_project.dto.PageRequestDTO;
import com.busanit501.real_first_project.dto.PageResponseDTO;

public interface InquiryService {
    Long register(InquiryDTO inquiryDTO);
    InquiryDTO readOne(Long ino);
    void modify(InquiryDTO inquiryDTO);
    void remove(Long ino);

    // 일반 목록 조회
    PageResponseDTO<InquiryDTO> list(PageRequestDTO pageRequestDTO);

    // 문의사항 목록 + 답변(댓글) 갯수 포함
    PageResponseDTO<InquiryListReplyCountDTO> listWithReplyCount(PageRequestDTO pageRequestDTO);
}