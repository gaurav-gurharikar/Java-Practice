public class PerfectNumber {
    public static void main(String[] args) {
        System.out.println(checkPerfectNumber(28));
    }
    public static boolean checkPerfectNumber(int num) {
        int totalSum=0;
        for(int i=1; i<num; i++) {
            if(num%i==0) totalSum += i;
        }
        if(totalSum==num) return true;
        return false;
    }
}
