package com.pancakelab.repository;

import com.pancakelab.model.Order;
import com.pancakelab.util.OrderLog;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RepositoryConcurrencyTest {
    public static void main(String[] args) {
        OrderLog.info("RepositoryConcurrencyTest...");
        final OrderRepository repo = new InMemoryOrderRepository();
        final int THREADS = 20;
        final int OPS_PER_THREAD = 200;

        List<Thread> workers = new ArrayList<>();
        Random rnd = new Random(42);

        for (int t = 0; t < THREADS; t++) {
            Thread th = new Thread(() -> {
                for (int i = 0; i < OPS_PER_THREAD; i++) {
                    int op = rnd.nextInt(3);
                    try {
                        if (op == 0) { // save
                            Order o = new Order("B" + i, 1 + (i % 300));
                            repo.save(o);
                        } else if (op == 1) { // findAll and remove one if any
                            var all = repo.findAll();
                            if (!all.isEmpty()) {
                                repo.deleteById(all.get(0).getId());
                            }
                        } else { // findById on random
                            var all = repo.findAll();
                            if (!all.isEmpty()) {
                                repo.findById(all.get(rnd.nextInt(all.size())).getId());
                            }
                        }
                    } catch (Throwable ex) {
                        throw new RuntimeException("Concurrency operation failed: " + ex);
                    }
                }
            });
            workers.add(th);
            th.start();
        }

        for (Thread th : workers) {
            try {
                th.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        OrderLog.info("All threads completed successfully.");
    }
}
