package com.busanit501.real_first_project.repository.search;

import com.busanit501.real_first_project.domain.Inquiry;
import com.busanit501.real_first_project.dto.InquiryListReplyCountDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InquirySearch {

    Page<Inquiry> searchAll(String[] types, String keyword, Pageable pageable);

    Page<InquiryListReplyCountDTO> searchWithReplyCount(String[] types, String keyword, Pageable pageable);
}