package com.busanit501.real_first_project.service;

import com.busanit501.real_first_project.domain.Notice;
import com.busanit501.real_first_project.dto.NoticeDTO;
import com.busanit501.real_first_project.dto.PageRequestDTO;
import com.busanit501.real_first_project.dto.PageResponseDTO;
import com.busanit501.real_first_project.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
@Transactional
public class NoticeServiceImpl implements NoticeService {

    private final ModelMapper modelMapper;
    private final NoticeRepository noticeRepository;

    @Override
    public Long register(NoticeDTO noticeDTO) {
        Notice notice = modelMapper.map(noticeDTO, Notice.class);
        log.info("공지사항 등록: " + notice);
        return noticeRepository.save(notice).getNno();
    }

    @Override
    public NoticeDTO readOne(Long nno) {
        Optional<Notice> result = noticeRepository.findById(nno);
        Notice notice = result.orElseThrow();
        return modelMapper.map(notice, NoticeDTO.class);
    }

    @Override
    public void modify(NoticeDTO noticeDTO) {
        Optional<Notice> result = noticeRepository.findById(noticeDTO.getNno());
        Notice notice = result.orElseThrow();

        // 엔티티의 change(String, String, boolean)와 DTO의 getter가 일치됨
        notice.change(
                noticeDTO.getTitle(),
                noticeDTO.getContent(),
                noticeDTO.isTopFixed()
        );

        noticeRepository.save(notice);
    }


    @Override
    public void remove(Long nno) {
        noticeRepository.deleteById(nno);
    }

    @Override
    public PageResponseDTO<NoticeDTO> list(PageRequestDTO pageRequestDTO) {
        String[] types = pageRequestDTO.getTypes();
        String keyword = pageRequestDTO.getKeyword();
        Pageable pageable = pageRequestDTO.getPageable("nno");

        // 만약 Querydsl을 적용했다면 noticeRepository.searchAll(types, keyword, pageable)로 변경하세요.
        Page<Notice> result = noticeRepository.findAll(pageable);

        List<NoticeDTO> dtoList = result.getContent().stream()
                .map(notice -> modelMapper.map(notice, NoticeDTO.class))
                .collect(Collectors.toList());

        return PageResponseDTO.<NoticeDTO>withAll()
                .pageRequestDTO(pageRequestDTO)
                .dtoList(dtoList)
                .total((int) result.getTotalElements())
                .build();
    }
}