public class No14 {
    public boolean no14(int[] nums) {
        boolean one=false;
        boolean four=false;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                one=true;
            }
            if(nums[i]==4){
                four=true;
            }
        }
        return !(one && four);

    }
    public static void main(String[] args) {
        int[] nums={1,4,5,6};
        No14 ob=new No14();
        System.out.println(ob.no14(nums));
    }
}
