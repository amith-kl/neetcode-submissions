class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> positionMap = new HashMap<>();
        for (int i=0; i<nums.length; i++) {
            int complement = target - nums[i];
            if (positionMap.containsKey(complement)) {
                return new int[] {positionMap.get(complement), i};
            }
            positionMap.put(nums[i], i);
        }
        return new int[]{};
    }
}
