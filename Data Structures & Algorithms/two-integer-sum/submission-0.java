class Solution {
    public int[] twoSum(int[] nums, int target) {
        int pos[] = new int[2];

        Map<Integer, Integer> resultMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (resultMap.containsKey(complement)) {
                pos[0] = resultMap.get(complement);
                pos[1] = i;
                return pos;
            }
            resultMap.put(nums[i], i);
        }
        return null;
    }
}
