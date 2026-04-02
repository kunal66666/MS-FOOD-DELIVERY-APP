package org.ex.orderservice.ratelimiterinmemory;

import java.util.concurrent.locks.ReentrantLock;

public class InMemoryRateLimiter {

    private final int capacity;
    private final int refillRatePerSecond;

    private int tokens;
    private long lastRefillTimestamp;

    private final ReentrantLock lock = new ReentrantLock();

    public InMemoryRateLimiter(int capacity, int refillRatePerSecond) {
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;
        this.tokens = capacity;
        this.lastRefillTimestamp = System.nanoTime();

        //Stores last refill time in nanoseconds.
        //Used to calculate how much time passed.
    }

    public boolean tryAcquire() {
        lock.lock();
        try {
            refillTokens();


            //Before checking tokens
            //We calculate how many new tokens should be added.

            if (tokens > 0) {
                tokens--;
                return true;
            }
            return false;

        } finally {
            lock.unlock();
        }
    }

    private void refillTokens() {
        long now = System.nanoTime();
        long elapsedTime = now - lastRefillTimestamp;

        long tokensToAdd =
                (elapsedTime * refillRatePerSecond) / 1_000_000_000L;

        if (tokensToAdd > 0) {
            tokens = (int) Math.min(capacity, tokens + tokensToAdd);
            lastRefillTimestamp = now;
        }
    }
}