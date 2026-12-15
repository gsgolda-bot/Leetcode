class Solution {
    public int[] twoSum(int[] nums, int target) {
        int [] return_arr = new int [2];
        HashMap <Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int key_val = target-nums[i];
            if(map.containsKey(key_val)){
                return_arr[0]=map.get(key_val);
                return_arr[1]=i;
                return return_arr;
            }
            map.put(nums[i],i);
        }
        return return_arr;
    }
}