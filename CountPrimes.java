public class CountPrimes {
    public static void main(String[] args) {
        System.out.println(countPrimes(10));
    }
    public static int countPrimes(int n) {
        int[] primes = new int[n];
        int totalPrimes=0;
        for(int i=2; i<primes.length; i++) {
            primes[i] = 1;
        }
        for(int i=2; i<primes.length; i++) {
            if(primes[i]==1) {
                for(int j=i*2; j<primes.length; j+=i) {
                    primes[j]=0;
                }
            }
        }
        for(int i=0; i<primes.length; i++) {
            totalPrimes += primes[i];
        }
        return totalPrimes;
    }
}
