package h2;

public class H2_main {

    private static long[] fibArray = new long[1000];

    public static long fibonacci(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static long fibonacciCached(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        if (fibArray[n] != 0) {
            return fibArray[n];
        }
        fibArray[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        return fibArray[n];
    }

    public static long fibonacciIterative(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        long a = 1;
        long b = 1;
        for (int i = 3; i <= n; i++) {
            long c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void benchmark(int n) {
        long start;
        long end;
        long result;

        start = System.nanoTime();
        result = fibonacci(n);
        end = System.nanoTime();
        System.out.println("Ergebnis (fibonacci): " + result);
        System.out.println("Vergangene Zeit (fibonacci): " + (end - start));

        System.out.println();
        
        start = System.nanoTime();
        result = fibonacciCached(n);
        end = System.nanoTime();
        System.out.println("Ergebnis (fibonacciCached): " + result);
        System.out.println("Vergangene Zeit (fibonacciCached): " + (end - start));

        System.out.println();
        
        start = System.nanoTime();
        result = fibonacciIterative(n);
        end = System.nanoTime();
        System.out.println("Ergebnis (fibonacciIterative): " + result);
        System.out.println("Vergangene Zeit (fibonacciIterative): " + (end - start));
    }

    public static void main(String[] args) {
        benchmark(40);
    }
}