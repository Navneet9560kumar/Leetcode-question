class Solution {
    public int[] arrayChange(int[] nums, int[][] arr) {
        Map<Integer, Integer>map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] ele : arr) {
            int oldVal = ele[0];
            int newVal = ele[1];
            int index = map.get(oldVal);

              // Replace the value in the original array
            nums[index] = newVal;
             map.remove(oldVal);
            map.put(newVal, index);

        }
         return nums;

    }
}