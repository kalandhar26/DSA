// Problem: Modular Exponentiation (a^b mod m, fast)
// Link: https://en.wikipedia.org/wiki/Modular_exponentiation
// Idea: Binary exponentiation with mod at each multiply — keeps numbers small.
// O(log b). Works for negative exponents via modular inverse (Fermat).

public class ModularExponentiation {

    public static long pow(long base, long exp, long mod) {
        long result = 1;
        base %= mod;
        if (base < 0) base += mod;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % mod;
            base = base * base % mod;
            exp >>= 1;
        }
        return result;
    }

    // modular inverse via Fermat's little theorem (mod prime)
    public static long modInverse(long a, long mod) {
        return pow(a, mod - 2, mod);
    }

    public static void main(String[] args) {
        System.out.println(pow(2, 10, 1000000007));  // 1024
        System.out.println(pow(3, 13, 1000000007));  // 1594323
        System.out.println(modInverse(3, 1000000007)); // inverse of 3 mod 1e9+7
    }
}
