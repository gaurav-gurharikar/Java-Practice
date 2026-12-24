import java.util.Arrays;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] strs = {"flower","flow","flight"};
        System.out.println(longestCommonPrefix(strs));
    }
    public static String longestCommonPrefix(String[] strs) {
        String lcs="";
        Arrays.sort(strs);
        for(int i=0; i<strs[0].length(); i++) {
            if(strs[0].charAt(i)!=strs[strs.length-1].charAt(i)) break;
            else lcs = lcs+strs[0].charAt(i);
        }
        return lcs;

        // int min=strs[0].length();
        // boolean unequal=false;
        // String lcp="";
        // for(int i=1; i<strs.length; i++) {
        //     if(strs[i].length()<min) min = strs[i].length();
        // }
        // for(int j=0; j<min; j++) {
        //     for(int i=0; i<strs.length-1; i++) {
        //         if(strs[i].charAt(j)!=strs[i+1].charAt(j)) {
        //             unequal = true;
        //             break;
        //         }
        //     }
        //     if(!unequal) lcp = lcp+strs[0].charAt(j);
        // }
        // return lcp;
    }
}
