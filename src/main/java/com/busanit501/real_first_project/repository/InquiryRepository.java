package com.busanit501.real_first_project.repository;

import com.busanit501.real_first_project.domain.Inquiry;
import com.busanit501.real_first_project.repository.search.InquirySearch; // 임포트 확인
import org.springframework.data.jpa.repository.JpaRepository;

// 💡 여기에 InquirySearch가 추가되어 있어야 searchAll을 쓸 수 있습니다!
public interface InquiryRepository extends JpaRepository<Inquiry, Long>, InquirySearch {
}