public class Fix34 {
    public int[] fix34(int[] nums) {
        int[] result = new int[nums.length];
        int[] fours = new int[nums.length];
        int f = 0;

        for (int num : nums) {
            if (num == 4) {
                fours[f++] = num;
            }
        }

        int fi = 0;
        int j = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 3) {
                result[j++] = 3;
                result[j++] = 4;
                fi++;
            }
            else if (nums[i] != 4) {
                result[j++] = nums[i];
            }
        }

        return result;
    }
}
