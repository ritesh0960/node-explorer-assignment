package com.iacuity.transaction.exceptions;

public class InvalidDepthException
        extends RuntimeException {

    public InvalidDepthException() {
        super("maxDepth must be a positive integer");
    }
}
