class Solution {
    public boolean isAnagram(String s, String t) {
        // anagram is a collection of letters in the same order
        // sorting each word first should make anagrams equal
        // then we compare. We can probably check for length for an early exit too.
        if (s.length() != t.length()){
            return false;
        } 
        // char[] cs = s.toCharArray(); Arrays.sort(cs); String t = new String(cs);
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        String sortedS = new String(chars);
        char[] chart = t.toCharArray();
        Arrays.sort(chart);
        String sortedT = new String(chart);
        return sortedS.equals(sortedT);
    }
}
