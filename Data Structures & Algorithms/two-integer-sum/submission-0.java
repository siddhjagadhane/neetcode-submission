class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seenMap = new HashMap<>();
        for(int i = 0; i<nums.length;i++){
            int current = nums[i];
            int partner = target - current;
            if(seenMap.containsKey(partner)){
                return new int[]{
                    seenMap.get(partner),i
                };
            }
            seenMap.put(current, i);
        }
        return new int[]{};
    }
}
