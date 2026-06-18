# API Response Design Documentation

## Overview

This document explains the structure and design of the JSON response returned by the **Graph Node Management System** API. The response provides detailed information about a graph node, including its metadata, relationships, transactions, and hierarchical structure.

---

## JSON Response Structure

### Root Node Attributes

- **`id`**: Unique identifier for the graph node.
- **`name`**: Name of the graph node.
- **`accountNumber`**: Account number associated with the node.
- **`parentId`**: ID of the parent node (if any). `null` indicates a root node.
- **`isRoot`**: Boolean indicating if the node is the root of the graph.
- **`isLeaf`**: Boolean indicating if the node is a leaf (has no children).
- **`level`**: The level of the node in the graph hierarchy (0 for root).

---

### Relationships

#### Parent Chain
- **`parentChain`**: A list of parent nodes leading to the root.
    - Each parent node contains:
        - **`id`**: Unique identifier of the parent node.
        - **`name`**: Name of the parent node.
        - **`accountNumber`**: Account number of the parent node.

#### Children
- **`children`**: A list of immediate child nodes.
    - Each child node contains:
        - **`id`**: Unique identifier of the child node.
        - **`name`**: Name of the child node.
        - **`accountNumber`**: Account number of the child node.

#### Children Tree
- **`childrenTree`**: A hierarchical tree structure of all descendants.
    - Each node in the tree contains:
        - **`id`**: Unique identifier of the node.
        - **`name`**: Name of the node.
        - **`children`**: List of child nodes (or `null` for leaf nodes).

---

### Transactions

#### Node Transactions
- **`transactions`**: A list of transactions directly associated with the node.
    - Each transaction contains:
        - **`txnId`**: Unique identifier of the transaction.
        - **`txnType`**: Type of the transaction (e.g., `POS`, `ATM`, `SALARY`, `TRANSFER`).
        - **`amount`**: Transaction amount.
        - **`currency`**: Currency of the transaction.
        - **`description`**: Description of the transaction.
        - **`direction`**: Indicates whether the transaction is a `CREDIT` or `DEBIT`.
        - **`timestamp`**: ISO 8601 timestamp of the transaction.

#### Next Level Transactions
- **`nextLevelTransactions`**: A list of transactions associated with the immediate child nodes.
    - Each transaction contains the same attributes as node transactions.

---

## Example JSON Response

```json
{
    "id": "N1",
    "name": "Node 1",
    "accountNumber": "ACC1001",
    "parentId": null,
    "isRoot": true,
    "isLeaf": false,
    "level": 0,
    "parentChain": [],
    "children": [
        {
            "id": "N2",
            "name": "Node 2",
            "accountNumber": "ACC1002"
        },
        {
            "id": "N3",
            "name": "Node 3",
            "accountNumber": "ACC1003"
        }
    ],
    "childrenTree": {
        "id": "N1",
        "name": "Node 1",
        "children": [
            {
                "id": "N2",
                "name": "Node 2",
                "children": [null, null]
            },
            {
                "id": "N3",
                "name": "Node 3",
                "children": [null, null]
            }
        ]
    },
    "transactions": [
        {
            "txnId": "T1",
            "txnType": "TRANSFER",
            "amount": 1050.0,
            "currency": "INR",
            "description": "TRANSFER transaction T1 on ACC1001",
            "direction": "CREDIT",
            "timestamp": "2025-01-01T10:00:00Z"
        },
        ...
    ],
    "nextLevelTransactions": [
        {
            "txnId": "T6",
            "txnType": "POS",
            "amount": 1300.0,
            "currency": "INR",
            "description": "POS transaction T6 on ACC1002",
            "direction": "DEBIT",
            "timestamp": "2025-01-01T15:00:00Z"
        },
        ...
    ]
}