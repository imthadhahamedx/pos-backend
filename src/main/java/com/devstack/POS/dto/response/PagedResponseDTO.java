package com.devstack.POS.dto.response;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class PagedResponseDTO<T> {

    private Long dataCount;

    private List<T> dataList;
}
