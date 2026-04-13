public class SwapEnds {
    public static int[] swapEnds(int[] nums) {
        int[] newArray=new int[nums.length];
        int temp=0;
        temp=nums[0];
        nums[0]=nums[nums.length-1];
        nums[nums.length-1]=temp;
        return nums;

    }

    public static void main(String[] args) {
        int[] nums={1,2,3};
        int[] res=swapEnds(nums);
        for(int a:res){
            System.out.println(a+" ");
        }
    }
}
