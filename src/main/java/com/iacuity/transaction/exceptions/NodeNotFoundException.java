package com.iacuity.transaction.exceptions;

public class NodeNotFoundException
        extends RuntimeException {

    public NodeNotFoundException(String id) {
        super("Graph node " + id + " does not exist");
    }
}
