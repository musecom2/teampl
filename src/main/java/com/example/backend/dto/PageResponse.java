package com.example.backend.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageResponse<T> {

    private List<T> content; // 실제 데이터
    private int page; // 현재 페이지
    private int size; // 페이지 크기
    private long totalElements;// 전체 개수
    private int totalPages; // 전체 페이지 수
    private boolean first;
    private boolean last;

    public PageResponse(List<T> content, int page, int size,
            long totalElements, int totalPages,
            boolean first, boolean last) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.first = first;
        this.last = last;
    }

}
