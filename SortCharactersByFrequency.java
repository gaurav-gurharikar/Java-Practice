import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SortCharactersByFrequency {
    public static void main(String[] args) {
        System.out.println(frequencySort("tree"));
    }
    public static String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        String str = "";
        for(int i=0; i<s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }
        List<Character> list = new ArrayList<>(map.keySet());
        list.sort((ob1, ob2) -> map.get(ob2)-map.get(ob1));
        for(char ch: list) {
            for(int i=0; i<map.get(ch); i++) {
                str += ch;
            }
        }
        return str;
    }
}
