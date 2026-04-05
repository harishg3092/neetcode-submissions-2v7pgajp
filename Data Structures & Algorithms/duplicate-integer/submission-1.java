class Solution {
    public boolean hasDuplicate(int[] nums) {
        int originalLength = nums.length;
        Set<Integer> nonDuplicateNums = new HashSet<>();

        for (int i = 0; i < originalLength; i++) {
            if (nonDuplicateNums.contains(nums[i]))
                return true;
            else
                nonDuplicateNums.add(nums[i]);
        }

        return false;
    }
}