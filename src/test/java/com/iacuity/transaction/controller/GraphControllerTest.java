package com.iacuity.transaction.controller;

import com.iacuity.transaction.dtos.GraphNodeResponse;
import com.iacuity.transaction.exceptions.GlobalExceptionHandler;
import com.iacuity.transaction.exceptions.NodeNotFoundException;
import com.iacuity.transaction.service.GraphService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class GraphControllerTest {

    private MockMvc mockMvc;
    @Mock
    private GraphService graphService;

    @InjectMocks
    private GraphController graphController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(graphController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void testGetNode_Success() throws Exception {
        GraphNodeResponse mockResponse = GraphNodeResponse.builder()
                .id("1")
                .name("Node 1")
                .build();

        Mockito.when(graphService.getNode(eq("1"), eq(1))).thenReturn(mockResponse);

        mockMvc.perform(get("/api/graph/nodes/1")
                        .param("maxDepth", "1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Node 1"));
    }

    @Test
    void testGetNode_NodeNotFound() throws Exception {
        NodeNotFoundException mockException = new NodeNotFoundException("1");

        Mockito.when(graphService.getNode(eq("1"), eq(1))).thenThrow(mockException);

        mockMvc.perform(get("/api/graph/nodes/1")
                        .param("maxDepth", "1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

}