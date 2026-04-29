package com.diegolima.healthplan.dto.output;

import lombok.Builder;

import java.util.List;


@Builder
public record PaginatedOutput<T>(
        List<T> data,
        int currentPage,
        int totalPages,
        int pageSize,
        long totalElements,
        boolean hasNext,
        boolean hasPrevious
) {
}
