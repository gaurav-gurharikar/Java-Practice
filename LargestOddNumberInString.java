public class LargestOddNumberInString {
    public static void main(String[] args) {
        System.out.println(largestOddNumber("3542"));
    }
    public static String largestOddNumber(String num) {
        int oddDigit=num.length()-1;
        String oddNumber="";
        for(int i=num.length()-1; i>=0; i--) {
            int value = Character.getNumericValue(num.charAt(i));
            if(value%2==0) oddDigit = i-1;
            else break;
        }
        if(oddDigit==num.length()-1) return num;
        for(int i=0; i<=oddDigit; i++) oddNumber = oddNumber + num.charAt(i);
        return oddNumber;
    }
}
