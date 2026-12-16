public class FindFirstAndLastPositionOfElementInSortedArray {
    public static void main(String[] args) {
        int nums[] = {5,7,7,8,8,10};
        int[] result = searchRange(nums, 8);
        System.out.println(result[0] + ", " + result[1]);
    }
    public static int[] searchRange(int[] nums, int target) {
        int low=0, high=nums.length-1;
        int firstIndex=-1, secondIndex=-1;
        while(low<=high) {
            int mid = (low+high)/2;
            if(nums[mid]==target) {
                firstIndex=mid;
                high=mid-1;
            }
            else if(nums[mid]<target) {
                low=mid+1;
            }
            else {
                high=mid-1;
            }
        }
        low=0;
        high=nums.length-1;
        while(low<=high) {
            int mid = (low+high)/2;
            if(nums[mid]==target) {
                secondIndex=mid;
                low=mid+1;
            }
            else if(nums[mid]<target) {
                low=mid+1;
            }
            else {
                high=mid-1;
            }
        }
        return new int[]{firstIndex, secondIndex};
    }
}
