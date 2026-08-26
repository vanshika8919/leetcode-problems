class Solution {
    public int missingMultiple(int[] nums, int k) {
        Set<Integer> multiples = new HashSet<>();
        //testing
        for(int num : nums){
            if(num > 0 && num % k == 0){
                multiples.add(num);
            }
        }

        int curr = k;
        while(multiples.contains(curr)){
            curr += k;
        }

        return curr;
    }
}