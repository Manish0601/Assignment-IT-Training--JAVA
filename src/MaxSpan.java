public class MaxSpan {
    public int maxSpan(int[] nums) {
        int maxSpan = 0;

        for (int i = 0; i < nums.length; i++) {
            int first = i;
            int last = i;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == nums[i]) {
                    last = j;
                }
            }

            int span = last - first + 1;
            maxSpan = Math.max(maxSpan, span);
        }

        return maxSpan;
    }
}
