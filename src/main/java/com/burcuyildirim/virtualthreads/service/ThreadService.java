package com.burcuyildirim.virtualthreads.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class ThreadService {

    private final ExecutorService virtualExecutor = Executors.newVirtualThreadPerTaskExecutor();
    private final ExecutorService platformExecutor = Executors.newFixedThreadPool(10);

    public long runVirtualTasks(int totalRequests) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(totalRequests);

        for (int i = 0; i < totalRequests; i++) {
            int id = i;
            virtualExecutor.submit(() -> {
                simulateIoTask("Virtual", id);
                latch.countDown();
            });
        }

        long start = System.currentTimeMillis();
        latch.await();
        return System.currentTimeMillis() - start;
    }

    public long runPlatformTasks(int totalRequests) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(totalRequests);

        for (int i = 0; i < totalRequests; i++) {
            int id = i;
            platformExecutor.submit(() -> {
                simulateIoTask("Platform", id);
                latch.countDown();
            });
        }

        long start = System.currentTimeMillis();
        latch.await();
        return System.currentTimeMillis() - start;
    }

    private void simulateIoTask(String type, int requestId) {
        try {
            Thread.sleep(2000);
            System.out.println(type + " Thread " + Thread.currentThread() + " finished request " + requestId);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
