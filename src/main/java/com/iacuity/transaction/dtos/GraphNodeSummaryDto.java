package com.iacuity.transaction.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class GraphNodeSummaryDto {

    private String id;

    private String name;

    private String accountNumber;
}
