// (LeetCode 560, Medium, 25 min)

class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        int count = 0;
        for (int num: nums) {
            int val = num - k;
            if (map.containsKey(val)) {
                count += map.get(val);
            }
            int oldCount = map.getOrDefault(num, 0);
            map.put(num, oldCount + 1);
        }
        return count;
    }
}