public class RotateString {
    public static void main(String[] args) {
        System.out.println(rotateString("abcde", "bcdea"));
    }
    public static boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false;
        if((s+s).contains(goal)) return true;
        else return false;

        // for (int i=0; i<s.length(); i++) {
        //     String newString = "";
        //     char temp = s.charAt(0);
        //     for (int j=1; j<s.length(); j++) {
        //         newString = newString + s.charAt(j);
        //     }
        //     newString = newString + temp;
        //     if(goal.equals(newString)) return true;
        //     else s = String.valueOf(newString);
        // }
        // return false;
    }
}
