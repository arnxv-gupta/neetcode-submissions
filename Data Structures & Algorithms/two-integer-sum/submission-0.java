class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            Integer idx = mp.get(nums[i]);
            if(idx != null){
                return new int[]{idx, i};
            }
            mp.put(target - nums[i], i);
        }
        return nums;
    }
}
