public class Recursion {
    static int factR(int n) {
        if (n == 1)
            return 1;
        return n * factR(n - 1);
    }
    static int fibR(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fibR(n - 1) + fibR(n - 2);
    }
    static int tribR(int n) {
        if (n == 0)
            return 0;
        if (n == 1 || n == 2)
            return 1;
        return tribR(n - 1) + tribR(n - 2) + tribR(n - 3);
    }

    public static void main(String[] args) {

        int a = factR(5);   
        int b = fibR(5);    
        int c = tribR(5);   
        int d = factR(4);    

        System.out.println("Factorial of 5 = " + a);
        System.out.println("Fibonacci of 5 = " + b);
        System.out.println("Tribonacci of 5 = " + c);
        System.out.println("Factorial of 4 = " + d);
    }
}