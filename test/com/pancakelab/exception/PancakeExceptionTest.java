package com.pancakelab.exception;

import com.pancakelab.util.OrderLog;

public class PancakeExceptionTest {
    public static void main(String[] args) {
        OrderLog.info("PancakeExceptionTest...");
        PancakeException ex = new PancakeException("Base error");
        if (!"Base error".equals(ex.getMessage())) {
            throw new RuntimeException("Message mismatch");
        }
        OrderLog.error("Caught (simulated): " + ex.getMessage());
    }
}
