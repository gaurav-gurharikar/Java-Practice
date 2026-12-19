//import java.util.HashMap;

public class MajorityElement {
    public static void main(String[] args) {
        int[] num = {2,2,1,1,1,2,2};
        System.out.println(majorityElement(num));
    }
    public static int majorityElement(int[] nums) {
        int element = nums[0];
        int count = 1;
        for(int i=1; i<nums.length; i++) {
            if(count==0) element = nums[i];

            if(nums[i]==element) count++;
            else count--;
        }
        int max=0;
        for(int i=0; i<nums.length; i++) {
            if(nums[i]==element) max++;
        }
        if(max>nums.length/2) return element;
        return -1;

        // HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        // for(int i=0; i<nums.length; i++) {
        //     if(!map.containsKey(nums[i])) {
        //         map.put(nums[i], 1);
        //     }
        //     else {
        //         map.put(nums[i], map.get(nums[i])+1);
        //     }
        // }
        // int max=0;
        // int majority=0;
        // for(int key : map.keySet()) {
        //     if(map.get(key) > max) {
        //         max = map.get(key);
        //         majority = key;
        //     }
        // }
        // if(max>nums.length/2) return majority;
        // return -1;
    }
}
