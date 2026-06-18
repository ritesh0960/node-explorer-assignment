package com.iacuity.transaction.dtos;

import com.iacuity.transaction.entity.NodeTransaction;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GraphNodeResponse {

    private String id;

    private String parentId;

    private String name;

    private String accountNumber;

    private Integer level;

    private Boolean isRoot;

    private Boolean isLeaf;

    private List<GraphNodeSummaryDto> parentChain;

    private List<GraphNodeSummaryDto> children;

    private List<NodeTransaction> transactions;

    private List<NodeTransaction> nextLevelTransactions;

    private ChildrenTreeDto childrenTree;
}
