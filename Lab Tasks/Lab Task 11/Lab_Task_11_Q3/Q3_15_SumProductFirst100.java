public class Q3_15_SumProductFirst100 {
    public static void main(String[] args) {
        long sumNatural = 0, sumEven = 0, sumOdd = 0, sumWhole = 0, sumPrime = 0;
        // Products quickly exceed the range of long, so BigInteger is used.
        java.math.BigInteger productNatural = java.math.BigInteger.ONE;
        java.math.BigInteger productEven = java.math.BigInteger.ONE;
        java.math.BigInteger productOdd = java.math.BigInteger.ONE;
        java.math.BigInteger productWhole = java.math.BigInteger.ONE;
        java.math.BigInteger productPrime = java.math.BigInteger.ONE;

        for (int i = 1; i <= 100; i++) {
            sumNatural += i;
            productNatural = productNatural.multiply(java.math.BigInteger.valueOf(i));
            sumWhole += (i - 1);
            productWhole = productWhole.multiply(java.math.BigInteger.valueOf(i - 1));
            if (i % 2 == 0) {
                sumEven += i;
                productEven = productEven.multiply(java.math.BigInteger.valueOf(i));
            } else {
                sumOdd += i;
                productOdd = productOdd.multiply(java.math.BigInteger.valueOf(i));
            }
            if (isPrime(i)) {
                sumPrime += i;
                productPrime = productPrime.multiply(java.math.BigInteger.valueOf(i));
            }
        }
        System.out.println("Natural numbers 1-100: sum=" + sumNatural + ", product=" + productNatural);
        System.out.println("Even numbers 1-100: sum=" + sumEven + ", product=" + productEven);
        System.out.println("Odd numbers 1-100: sum=" + sumOdd + ", product=" + productOdd);
        System.out.println("Whole numbers 0-99: sum=" + sumWhole + ", product=" + productWhole);
        System.out.println("Prime numbers 1-100: sum=" + sumPrime + ", product=" + productPrime);
    }
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) if (n % i == 0) return false;
        return true;
    }
}
