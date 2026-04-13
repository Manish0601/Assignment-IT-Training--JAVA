public class Sum3 {
    public static int sum3(int[] nums) {
        int sum=0;
        sum=nums[0]+nums[1]+nums[2];
        return sum;

    }

    public static void main(String[] args) {
        int[] nums={1,2,3};
        System.out.println(sum3(nums));
    }
}
