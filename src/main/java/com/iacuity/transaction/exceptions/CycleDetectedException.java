package com.iacuity.transaction.exceptions;

public class CycleDetectedException
        extends RuntimeException {

    public CycleDetectedException() {
        super("Cycle detected in graph");
    }
}
