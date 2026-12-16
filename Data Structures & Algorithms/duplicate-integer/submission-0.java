class Solution {
    public boolean hasDuplicate(int[] nums) {
        List<Integer> visited = new ArrayList<>();
        for (int n: nums) {
            if (visited.contains(n)) {
                return true;
            }
            visited.add(n);
        }
        return false;
    }
}