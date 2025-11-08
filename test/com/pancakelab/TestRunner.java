package com.pancakelab;

import com.pancakelab.util.OrderLog;

public class TestRunner {
    public static void main(String[] args) {
        String[] tests = {
                // validation
                "com.pancakelab.validation.OrderValidatorTest",
                "com.pancakelab.validation.PancakeValidatorTest",
                // service
                "com.pancakelab.service.PancakeServiceTest",
                // factory
                "com.pancakelab.factory.PancakeFactoryTest",
                // exceptions
                "com.pancakelab.exception.PancakeExceptionTest",
                "com.pancakelab.exception.InvalidOrderExceptionTest",
                "com.pancakelab.exception.RecipeNotFoundExceptionTest",
                "com.pancakelab.exception.InvalidTransitionExceptionTest",
                "com.pancakelab.exception.ValidationExceptionTest",
                // repository (must be last)
                "com.pancakelab.repository.InMemoryOrderRepositoryTest",
                "com.pancakelab.repository.RepositoryConcurrencyTest"
        };
        int passed = 0;
        int failed = 0;
        OrderLog.info("Running tests...");
        for (String t : tests) {
            try {
                OrderLog.info("\n--- " + t + " ---");
                Class.forName(t).getMethod("main", String[].class).invoke(null, (Object) null);
                OrderLog.info("PASSED: " + t);
                passed++;
            } catch (Throwable ex) {
                Throwable cause = ex.getCause() != null ? ex.getCause() : ex;
                OrderLog.info("FAILED: " + t);
                OrderLog.info("Cause: " + cause);
                failed++;
            }
        }
        OrderLog.info("\nSummary: Passed=" + passed + " Failed=" + failed);
        if (failed > 0) System.exit(1);
    }
}
