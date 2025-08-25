# Virtual vs Platform Threads Load Test

This project demonstrates a simple load test comparing **platform threads** and **virtual threads** in Java 21.

## Load Test Summary

Tested with **50, 100, and 500 concurrent requests**:

- Platform threads handled requests using standard system threads.
- Virtual threads handled requests using lightweight threads.

Virtual threads allow handling a larger number of concurrent requests efficiently compared to platform threads.
