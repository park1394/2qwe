package com.busanit501.real_first_project.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;

@Getter
@ToString
public class PageResponseDTO<E> {
    private int page;
    private int size;
    private int total;
    private int start;
    private int end;
    private boolean prev;
    private boolean next;
    private List<E> dtoList;

    @Builder(builderMethodName = "withAll")
    public PageResponseDTO(PageRequestDTO pageRequestDTO, List<E> dtoList, int total) {
        this.page = pageRequestDTO.getPage();
        this.size = pageRequestDTO.getSize();
        this.total = total;
        // ⭐ 핵심: 전달받은 dtoList가 null이면 빈 리스트를 강제로 주입
        this.dtoList = (dtoList != null) ? dtoList : new ArrayList<>();

        if(total <= 0) return;

        this.end = (int)(Math.ceil(this.page/10.0)) * 10;
        this.start = this.end - 9;
        int last = (int)(Math.ceil(total/(double)size));
        this.end = end > last ? last : end;
        this.prev = this.start > 1;
        this.next = total > this.end * this.size;
    }
}