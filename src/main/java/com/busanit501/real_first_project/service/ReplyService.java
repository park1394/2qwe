package com.busanit501.real_first_project.service;

import com.busanit501.real_first_project.dto.*;

public interface ReplyService {
    Long register(ReplyDTO replyDTO);
    ReplyDTO read(Long rno);
    void modify(ReplyDTO replyDTO);
    void remove(Long rno);
    PageResponseDTO<ReplyDTO> getListOfInquiry(Long ino, PageRequestDTO pageRequestDTO);
}