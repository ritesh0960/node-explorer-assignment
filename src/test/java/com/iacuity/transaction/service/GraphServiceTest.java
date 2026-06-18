package com.iacuity.transaction.service;

import com.iacuity.transaction.dtos.GraphNodeResponse;
import com.iacuity.transaction.entity.GraphNode;
import com.iacuity.transaction.exceptions.NodeNotFoundException;
import com.iacuity.transaction.store.GraphDataStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GraphServiceTest {

    @Mock
    private GraphDataStore store;

    @InjectMocks
    private GraphService graphService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetNode_Success() {
        GraphNode mockNode = new GraphNode();
        mockNode.setId("1");
        mockNode.setName("Node 1");

        when(store.getNodeByIdMap()).thenReturn(new HashMap<>() {{
            put("1", mockNode);
        }});
        when(store.getChildrenByParentIdMap()).thenReturn(Collections.emptyMap());

        GraphNodeResponse response = graphService.getNode("1", 1);

        assertNotNull(response);
        assertEquals("1", response.getId());
        assertEquals("Node 1", response.getName());
    }

    @Test
    void testGetNode_NodeNotFound() {
        when(store.getNodeByIdMap()).thenReturn(Collections.emptyMap());

        assertThrows(NodeNotFoundException.class, () -> graphService.getNode("1", 1));
    }
}