class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Iterate through array, adding to a hashmap
        // hashmap key is the number, and value is the frequency of it
        // We use map.put(i, map.getOrDefault(i,0) + 1); to increment value-counts
        // Need a List of arrays, size nums.length+1
        // each index is the frequency, and holds a list of values with that frequency
        Map<Integer, Integer> map = new HashMap<>();
        int key;
        int value;
        List<Integer>[] slots = new List[nums.length+1];
        int[] result = new int[k];
        int count = 0;

        // Assign ints to values/keys(frequency)
        for(int i : nums){
            map.put(i, map.getOrDefault(i,0) + 1);
        }

        //populate each list
        for (int n = 0; n < slots.length; n++){
            slots[n] = new ArrayList<>();
        }

        //Extract from hashmap into slots
        for(Map.Entry<Integer, Integer> e : map.entrySet()){
            key = e.getKey();
            value = e.getValue();
            slots[value].add(key);
        }

        for (int i = slots.length - 1; i > 0; i--){
            for(int num: slots[i]){
                result[count] = num;
                count++;
                if (count == k){
                    return result;
                }
            }
        }
        return result;

    }
}
