public class FirstLast6 {
    public static boolean firstLast6(int[] nums) {
        if(nums[0]==6 || nums[nums.length-1]==6){
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
        int[] nums={1,2,6,5};
        System.out.println(firstLast6(nums));
    }
}
