package com.busanit501.real_first_project.repository.search;

import com.busanit501.real_first_project.domain.Inquiry;
import com.busanit501.real_first_project.domain.QInquiry;
import com.busanit501.real_first_project.domain.QReply;
import com.busanit501.real_first_project.dto.InquiryListReplyCountDTO;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPQLQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.QuerydslRepositorySupport;

import java.util.List;

public class InquirySearchImpl extends QuerydslRepositorySupport implements InquirySearch {

    public InquirySearchImpl() {
        super(Inquiry.class);
    }

    @Override
    public Page<Inquiry> searchAll(String[] types, String keyword, Pageable pageable) {
        QInquiry inquiry = QInquiry.inquiry;
        JPQLQuery<Inquiry> query = from(inquiry);

        if(types != null && types.length > 0 && keyword != null) {
            BooleanBuilder booleanBuilder = new BooleanBuilder();
            for(String type : types) {
                switch (type){
                    case "t": booleanBuilder.or(inquiry.title.contains(keyword)); break;
                    case "c": booleanBuilder.or(inquiry.content.contains(keyword)); break;
                    case "w": booleanBuilder.or(inquiry.writer.contains(keyword)); break;
                }
            }
            query.where(booleanBuilder);
        }
        query.where(inquiry.ino.gt(0L));

        this.getQuerydsl().applyPagination(pageable, query);

        List<Inquiry> list = query.fetch();
        long total = query.fetchCount();

        return new PageImpl<>(list, pageable, total);
    }

    @Override
    public Page<InquiryListReplyCountDTO> searchWithReplyCount(String[] types, String keyword, Pageable pageable) {
        QInquiry inquiry = QInquiry.inquiry;
        QReply reply = QReply.reply;

        JPQLQuery<Inquiry> query = from(inquiry);
        // 문의사항과 답변(Reply)을 조인 (Inquiry 엔티티 내에 reply 연관관계 설정 확인 필요)
        query.leftJoin(reply).on(reply.inquiry.eq(inquiry));
        query.groupBy(inquiry);

        if(types != null && types.length > 0 && keyword != null) {
            BooleanBuilder booleanBuilder = new BooleanBuilder();
            for(String type : types) {
                switch (type){
                    case "t": booleanBuilder.or(inquiry.title.contains(keyword)); break;
                    case "c": booleanBuilder.or(inquiry.content.contains(keyword)); break;
                    case "w": booleanBuilder.or(inquiry.writer.contains(keyword)); break;
                }
            }
            query.where(booleanBuilder);
        }
        query.where(inquiry.ino.gt(0L));

        // DTO로 바로 조회 (Projections 사용)
        JPQLQuery<InquiryListReplyCountDTO> dtoQuery = query.select(Projections.bean(InquiryListReplyCountDTO.class,
                inquiry.ino,
                inquiry.title,
                inquiry.writer,
                inquiry.regDate,
                inquiry.secret, // 비밀글 여부 추가
                reply.count().as("replyCount")
        ));

        this.getQuerydsl().applyPagination(pageable, dtoQuery);

        List<InquiryListReplyCountDTO> dtoList = dtoQuery.fetch();
        long total = dtoQuery.fetchCount();

        return new PageImpl<>(dtoList, pageable, total);
    }
}