public class Reverse3 {
    public static int[] reverse3(int[] nums) {
        int[] res=new int[nums.length];
        res[0]=nums[nums.length-1];
        res[1]=nums[nums.length-2];
        res[2]=nums[nums.length-3];
        return res;
    }
    public static void main(String[] args) {
        int[] nums={1,2,3};
        int[] res=reverse3(nums);
        for(int a:res){
            System.out.println(a+" ");
        }


    }
}
