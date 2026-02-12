package src;

public class Fibonacci {
    
    /**
     * Calculates the nth Fibonacci number using iterative approach
     * F(0) = 0, F(1) = 1, F(n) = F(n-1) + F(n-2) for n > 1
     */
    public long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Input must be non-negative");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        long prev = 0;
        long current = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + current;
            prev = current;
            current = next;
        }
        return current;
    }
}
