public class CountEvens {
    public static int countEvens(int[] nums) {
        int count =0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] nums={1,2,4,6,8,10};
        System.out.println(countEvens(nums));
    }
}
