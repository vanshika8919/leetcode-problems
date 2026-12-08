class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[] result = new int[2];
        
        Map <Integer, Integer> seen = new HashMap<>();
        
        for(int i=0; i<n; i++){
            int diff = target - nums[i];
            if(seen.containsKey(diff)){
                result[0]= seen.get(diff);
                result[1]= i;
                break;
            }
            seen.put(nums[i],i);
        }
        return result;
    }
}