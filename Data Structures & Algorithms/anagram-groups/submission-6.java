class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Group by sorted anagram key, string as value
        // String /  List<String> map
        // return list of list<string>
        Map<String, List<String>> map = new HashMap<>();
        char[] charArray;
        for (String s: strs){
            charArray = s.toCharArray();
            Arrays.sort(charArray);
            map.computeIfAbsent(String.valueOf(charArray), k -> new ArrayList<>()).add(s);
        }
        // Now we have a hashmap where each value is the group of anagrams
        // We need to create a List of List<Strings> and add each list to it.
        return new ArrayList<>(map.values());
    }
}
