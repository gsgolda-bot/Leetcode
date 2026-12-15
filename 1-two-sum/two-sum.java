class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int key_val = target-nums[i];
            if(map.containsKey(key_val)){
                return new int []{map.get(key_val),i};
            }
            map.put(nums[i],i);
        }
        return new int []{};
    }
}