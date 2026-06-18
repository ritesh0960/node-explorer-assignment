package com.iacuity.transaction.service;

import com.iacuity.transaction.dtos.ChildrenTreeDto;
import com.iacuity.transaction.dtos.GraphNodeResponse;
import com.iacuity.transaction.dtos.GraphNodeSummaryDto;
import com.iacuity.transaction.entity.GraphNode;
import com.iacuity.transaction.entity.NodeTransaction;
import com.iacuity.transaction.exceptions.CycleDetectedException;
import com.iacuity.transaction.exceptions.InvalidDepthException;
import com.iacuity.transaction.exceptions.NodeNotFoundException;
import com.iacuity.transaction.store.GraphDataStore;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class GraphService {

    private final GraphDataStore store;
    private static final Logger log = LoggerFactory.getLogger(GraphService.class);
    public GraphNodeResponse getNode(
            String nodeId,
            Integer maxDepth) {
        if (maxDepth < 0) {
            log.warn("Invalid maxDepth: {}. It must be a non-negative integer.", maxDepth);
            throw new InvalidDepthException();
        }
        GraphNode node =
                store.getNodeByIdMap().get(nodeId);

        if (Objects.isNull(node)) {
            log.warn("The graph node is not available with the Node Id: {}", nodeId);
            throw new NodeNotFoundException(nodeId);
        }
        log.info("Fetching node with id: {} from the data store and its value is: {}", nodeId, node.toString());
        log.info("Processing node with id: {} and maxDepth: {} for level calculation", nodeId, maxDepth);
        int level = computeLevel(node);
        log.info("Collecting the parent transaction nodes for node with id: {}", nodeId);
        List<GraphNodeSummaryDto> parentChain =
                buildParentChain(node);
        log.info("Collecting the children transactions for node with id: {}", nodeId);
        List<GraphNode> children =
                store.getChildrenByParentIdMap()
                        .getOrDefault(
                                nodeId,
                                Collections.emptyList());
        log.info("Collecting the next level transactions for node with id: {}", nodeId);
        List<NodeTransaction> childTransactions =
                children.stream()
                        .flatMap(child ->
                                child.getTransactions().stream())
                        .toList();

        return GraphNodeResponse.builder()
                .id(node.getId())
                .parentId(node.getParentId())
                .name(node.getName())
                .accountNumber(node.getAccountNumber())
                .level(level)
                .isRoot(level == 0)
                .isLeaf(children.isEmpty())
                .parentChain(parentChain)
                .children(children.stream().map(child -> GraphNodeSummaryDto.builder()
                        .id(child.getId())
                        .name(child.getName())
                        .accountNumber(child.getAccountNumber())
                        .build())
                        .toList())
                .transactions(node.getTransactions())
                .nextLevelTransactions(childTransactions)
                .childrenTree(
                        buildTree(
                                nodeId,
                                maxDepth,
                                new HashSet<>()))
                .build();
    }

    private int computeLevel(GraphNode node) {

        int level = 0;

        Set<String> visited = new HashSet<>();

        GraphNode current = node;

        while (current.getParentId() != null) {
            //If Id is already visited, it means we have a cycle in the graph
            if (!visited.add(current.getId())) {
                log.warn("Cycle detected in the graph while computing level for node with id: {}", node.getId());
                throw new CycleDetectedException();
            }

            GraphNode parent =
                    store.getNodeByIdMap()
                            .get(current.getParentId());

            if (parent == null) {
                return 0;
            }

            level++;
            current = parent;
        }

        return level;
    }

    private List<GraphNodeSummaryDto> buildParentChain(
            GraphNode node) {

        List<GraphNodeSummaryDto> chain =
                new ArrayList<>();

        Set<String> visited =
                new HashSet<>();

        String parentId =
                node.getParentId();

        while (parentId != null) {
            //If Id is already visited, it means we have a cycle in the graph
            if (!visited.add(parentId)) {
                log.warn("Cycle detected in the graph while building parent chain for node with id: {}", node.getId());
                throw new CycleDetectedException();
            }

            GraphNode parent =
                    store.getNodeByIdMap()
                            .get(parentId);

            if (parent == null) {
                break;
            }
            GraphNodeSummaryDto parentGraphNode =
                    GraphNodeSummaryDto.builder()
                            .id(parent.getId())
                            .name(parent.getName())
                            .accountNumber(parent.getAccountNumber())
                            .build();
            chain.add(parentGraphNode);

            parentId =
                    parent.getParentId();
        }

        Collections.reverse(chain);

        return chain;
    }

    private ChildrenTreeDto buildTree(
            String nodeId,
            int depth,
            Set<String> visited) {

        if (depth < 0) {
            return null;
        }

        if (!visited.add(nodeId)) {
            log.info("Cycle detected in the graph while building children tree for node with id: {}", nodeId);
            throw new CycleDetectedException();
        }
        log.info("Building children tree for node with id: {} at depth: {}", nodeId, depth);
        GraphNode node =
                store.getNodeByIdMap().get(nodeId);

        List<ChildrenTreeDto> children =
                store.getChildrenByParentIdMap()
                        .getOrDefault(
                                nodeId,
                                Collections.emptyList())
                        .stream()
                        .map(child ->
                                buildTree(
                                        child.getId(),
                                        depth - 1,
                                        new HashSet<>(visited)))
                        .toList();

        return ChildrenTreeDto.builder()
                .id(node.getId())
                .name(node.getName())
                .children(children)
                .build();
    }
}
