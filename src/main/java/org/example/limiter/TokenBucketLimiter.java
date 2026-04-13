package org.example.limiter;

public class TokenBucketLimiter implements ILimiter{

    private double tokens;
    private final double capacity;
    private  long lastRefillTime;
    private final int refillRate;

    public TokenBucketLimiter( long capacity, int refillRate) {
        this.tokens = capacity;
        this.capacity = capacity;
        this.lastRefillTime = System.nanoTime();
        this.refillRate = refillRate;
    }

    public synchronized Boolean allowRequest() {
        refill();

        if(tokens > 1) {
            tokens--;
            return true;
        }

        return false;
    }

    private void refill() {
        long now = System.nanoTime();
        double tokensToAdd = (now - lastRefillTime) / 1_000_000_000.0 * refillRate;

        tokens = Math.min(capacity, tokens + tokensToAdd);
//        System.out.println("Tokens refilled: " + tokens);
        this.lastRefillTime = now;
    }
}
