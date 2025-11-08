package com.pancakelab.repository;

import com.pancakelab.model.Order;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;

public class InMemoryOrderRepositoryTest {

    private int passed = 0;
    private int failed = 0;

    public static void main(String[] args) {
        new InMemoryOrderRepositoryTest().runAll();
    }

    private void runAll() {
        try {
            test_save_and_findById();
            test_findAll_returnsSnapshot();
            test_deleteById_removesEntry();
            test_deleteById_nonExisting_safe();
            test_concurrentAccess_smoke();
        } catch (Throwable t) {
            t.printStackTrace();
            System.err.println("Unexpected error: " + t);
        }

        System.out.println("\nTests passed: " + passed + ", failed: " + failed);
        if (failed > 0) throw new RuntimeException("Some tests failed");
    }

    // ---------- TESTS ----------

    /**
     * Basic save and findById test
     */
    private void test_save_and_findById() {
        InMemoryOrderRepository repo = new InMemoryOrderRepository();
        Order o1 = new Order("A-Building", 101);

        repo.save(o1);
        Optional<Order> found = repo.findById(o1.getId());

        assertTrue("Order should be found", found.isPresent());
        assertSame("Repository should return same instance", o1, found.get());
        pass("test_save_and_findById");
    }

    /**
     * Ensure findAll returns snapshot (not live view)
     */
    private void test_findAll_returnsSnapshot() {
        InMemoryOrderRepository repo = new InMemoryOrderRepository();
        Order o1 = new Order("B-Building", 201);
        Order o2 = new Order("B-Building", 202);

        repo.save(o1);
        repo.save(o2);

        List<Order> snapshot = repo.findAll();
        repo.deleteById(o1.getId());

        assertEquals("Snapshot should contain 2 entries", 2, snapshot.size());
        assertTrue("Snapshot still contains both", snapshot.contains(o1) && snapshot.contains(o2));
        pass("test_findAll_returnsSnapshot");
    }

    /**
     * Deleting an existing order removes it
     */
    private void test_deleteById_removesEntry() {
        InMemoryOrderRepository repo = new InMemoryOrderRepository();
        Order o1 = new Order("C-Building", 301);

        repo.save(o1);
        repo.deleteById(o1.getId());

        assertTrue("Deleted order should be absent", repo.findById(o1.getId()).isEmpty());
        pass("test_deleteById_removesEntry");
    }

    /**
     * Deleting a non-existing order should not throw or affect state
     */
    private void test_deleteById_nonExisting_safe() {
        InMemoryOrderRepository repo = new InMemoryOrderRepository();
        Order o1 = new Order("D-Building", 401);
        repo.save(o1);

        try {
            repo.deleteById("NON_EXISTING_ID");
        } catch (Exception e) {
            fail("Deleting non-existing ID should not throw exception");
            return;
        }

        assertTrue("Existing order should remain intact", repo.findById(o1.getId()).isPresent());
        pass("test_deleteById_nonExisting_safe");
    }

    /**
     * Concurrent access safety test
     */
    private void test_concurrentAccess_smoke() {
        InMemoryOrderRepository repo = new InMemoryOrderRepository();

        final int threads = 5;
        final int perThread = 100;
        CountDownLatch latch = new CountDownLatch(threads);

        for (int t = 0; t < threads; t++) {
            final int ti = t;
            new Thread(() -> {
                for (int i = 0; i < perThread; i++) {
                    repo.save(new Order("E-Building-" + ti, i + 1));
                }
                latch.countDown();
            }).start();
        }

        try {
            latch.await();
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }

        int expected = threads * perThread;
        assertEquals("All unique orders should be present", expected, repo.findAll().size());
        pass("test_concurrentAccess_smoke");
    }

    // ---------- ASSERT HELPERS ----------

    private void assertTrue(String msg, boolean cond) {
        if (!cond) fail(msg);
    }

    private void assertEquals(String msg, int expected, int actual) {
        if (expected != actual) fail(msg + " (expected " + expected + ", got " + actual + ")");
    }

    private void assertSame(String msg, Object expected, Object actual) {
        if (expected != actual) fail(msg + " (not same reference)");
    }

    private void pass(String name) {
        passed++;
        System.out.println("✔ " + name);
    }

    private void fail(String msg) {
        failed++;
        System.err.println("✘ " + msg);
    }
}