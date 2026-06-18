package com.iacuity.transaction.store;

import com.iacuity.transaction.entity.GraphNode;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GraphDataStore {

    private final ObjectMapper mapper;

    private final Map<String, GraphNode> nodeByIdMap =
            new ConcurrentHashMap<>();

    private final Map<String, List<GraphNode>> childrenByParentIdMap =
            new ConcurrentHashMap<>();

    private final Logger log = LoggerFactory.getLogger(GraphDataStore.class);

    @PostConstruct
    public void initialize() throws IOException {
        log.info("Initializing GraphDataStore by loading graph data from transactions-graph.json");
        ClassPathResource resource =
                new ClassPathResource(
                        "transactions-graph.json");

        JsonNode root =
                mapper.readTree(resource.getInputStream());

        List<GraphNode> nodes =
                mapper.convertValue(
                        root.get("nodes"),
                        new TypeReference<List<GraphNode>>() {});

        nodeByIdMap.putAll(
                nodes.stream()
                        .collect(Collectors.toMap(
                                GraphNode::getId,
                                node -> node
                        ))
        );

        childrenByParentIdMap.putAll(
                nodes.stream()
                        .filter(node -> node.getParentId() != null)
                        .collect(Collectors.groupingBy(
                                GraphNode::getParentId
                        ))
        );
        log.info("GraphDataStore initialization completed. Loaded {} nodes into the data store.", nodeByIdMap.size());
    }

    public Map<String, GraphNode> getNodeByIdMap() {
        return nodeByIdMap;
    }

    public Map<String, List<GraphNode>> getChildrenByParentIdMap() {
        return childrenByParentIdMap;
    }
}

