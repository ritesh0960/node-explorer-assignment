package com.iacuity.transaction.controller;

import com.iacuity.transaction.dtos.GraphNodeResponse;
import com.iacuity.transaction.service.GraphService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/graph/nodes")
@RequiredArgsConstructor
public class GraphController {

    private final GraphService graphService;
    private static final Logger log = LoggerFactory.getLogger(GraphController.class);

    @GetMapping("/{id}")
    public ResponseEntity<GraphNodeResponse> getNode(
            @PathVariable String id,

            @RequestParam(
                    defaultValue = "1")
            Integer maxDepth) {
        log.info("Received request for node with id: {} and maxDepth: {}", id, maxDepth);
        return ResponseEntity.ok(graphService.getNode(
                id,
                maxDepth));
    }
}
