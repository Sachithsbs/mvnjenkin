package src;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class FibonacciTest {
    
    private Fibonacci fibonacci;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("Starting Fibonacci Tests ===");
    }
    
    @BeforeEach
    void setUp() {
        fibonacci = new Fibonacci();
        System.out.println("-> Setup complete");
    }
    
    @Test
    void testFibonacciZero() {
        System.out.println("Running testFibonacciZero()");
        assertEquals(0, fibonacci.fibonacci(0));
        System.out.println("testFibonacciZero() PASSED");
    }
    
    @Test
    void testFibonacciOne() {
        System.out.println("Running testFibonacciOne()");
        assertEquals(1, fibonacci.fibonacci(1));
        System.out.println("testFibonacciOne() PASSED");
    }
    
    @Test
    void testFibonacciFive() {
        System.out.println("Running testFibonacciFive()");
        assertEquals(5, fibonacci.fibonacci(5));
        System.out.println("testFibonacciFive() PASSED");
    }
    
    @Test
    void testFibonacciTen() {
        System.out.println("Running testFibonacciTen()");
        assertEquals(55, fibonacci.fibonacci(10));
        System.out.println("testFibonacciTen() PASSED");
    }
    
    @Test
    void testNegativeInput() {
        System.out.println("Running testNegativeInput()");
        assertThrows(IllegalArgumentException.class, () -> fibonacci.fibonacci(-1));
        System.out.println("testNegativeInput() PASSED");
    }
    
    @AfterEach
    void tearDown() {
        System.out.println("<- Teardown complete\n");
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("=== All Tests Finished Successfully ===");
    }
}
