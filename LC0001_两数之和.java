// >>> BEGIN VERSION [v1]
/*
 * LC 1 · 两数之和 | 版本：v1
 * 更新时间：2026-12-09 01:27
 */
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int need=target-nums[i];
            if(seen.containsKey(need)){
                return new int[]{seen.get(need),i};
            }
            seen.put(nums[i],i);
        }
        return new int[]{};
    }
}
// <<< END VERSION [v1]
