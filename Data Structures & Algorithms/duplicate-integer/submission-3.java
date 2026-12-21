class Solution {
    public boolean hasDuplicate(int[] nums) {
        // make a hashset for o1 lookup and storing seen ints
        Set<Integer> set = new HashSet<>();
        for(int i : nums){
            if (!set.add(i)){
                return true;
            }
        }
        return false;
    }
}