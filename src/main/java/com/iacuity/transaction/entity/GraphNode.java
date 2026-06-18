package com.iacuity.transaction.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class GraphNode {
    private String id;
    private String parentId;
    private String name;
    private String accountNumber;
    private List<NodeTransaction> transactions;
}

