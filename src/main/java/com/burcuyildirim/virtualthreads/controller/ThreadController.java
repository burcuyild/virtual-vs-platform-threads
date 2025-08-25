package com.burcuyildirim.virtualthreads.controller;

import com.burcuyildirim.virtualthreads.service.ThreadService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ThreadController {

    private final ThreadService threadService;

    public ThreadController(ThreadService threadService) {
        this.threadService = threadService;
    }

    @GetMapping("/platform")
    public String platformEndpoint(@RequestParam int totalRequests) throws InterruptedException {
        long duration = threadService.runPlatformTasks(totalRequests);
        return "Platform threads for " + totalRequests + " requests completed in " + duration + " ms";
    }

    @GetMapping("/virtual")
    public String virtualEndpoint(@RequestParam int totalRequests) throws InterruptedException {
        long duration = threadService.runVirtualTasks(totalRequests);
        return "Virtual threads for " + totalRequests + " requests completed in " + duration + " ms";
    }
}
