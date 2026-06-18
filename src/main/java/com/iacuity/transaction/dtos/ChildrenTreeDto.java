package com.iacuity.transaction.dtos;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ChildrenTreeDto {

    private String id;

    private String name;

    private List<ChildrenTreeDto> children;
}
