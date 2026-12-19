// Problem: LCM and GCD of Two Numbers (generic demo)
// Link: https://www.geeksforgeeks.org/lcm-and-gcd-of-two-numbers/
// Idea: lcm(a,b) = a*b/gcd(a,b). Show both computations. O(log(min)).

public class LCMAndGCD {

    public static int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }

    public static int lcm(int a, int b) {
        return a / gcd(a, b) * b; // divide first to avoid overflow
    }

    public static void main(String[] args) {
        System.out.println("gcd(48,18) = " + gcd(48, 18)); // 6
        System.out.println("lcm(48,18) = " + lcm(48, 18)); // 144
        System.out.println("gcd(17,5)  = " + gcd(17, 5));  // 1
        System.out.println("lcm(17,5)  = " + lcm(17, 5));  // 85
    }
}
