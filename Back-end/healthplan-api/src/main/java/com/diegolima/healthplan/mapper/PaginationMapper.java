package com.diegolima.healthplan.mapper;

import com.diegolima.healthplan.dto.output.PaginatedOutput;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class PaginationMapper {

    public <T, R> PaginatedOutput<R> toResponse(Page<T> page, Function<T, R> mapper) {
        if (page == null) {
            return null;
        }

        return PaginatedOutput.<R>builder()
                .data(page.getContent().stream()
                        .map(mapper)
                        .toList())
                .currentPage(page.getNumber())
                .totalPages(page.getTotalPages())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }
}
