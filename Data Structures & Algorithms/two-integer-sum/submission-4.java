class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Returns indices, so no enhanced for loop(smaller first)
        // This one uses a hashmap to identify potential values
        // attempt to put in the compliment, and which index it was found at
        // if it already exists, then we have the target. 
        // return index of compliment and current index

        int complement;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            complement = target - nums[i];
            if(map.containsKey(complement)){
                return new int[] {map.get(complement),i};
            }
            map.put(nums[i],i);
        }



        return new int[] {1,1};
    }
}
