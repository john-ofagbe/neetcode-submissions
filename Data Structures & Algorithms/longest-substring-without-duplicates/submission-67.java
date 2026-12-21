class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longestLengthSubstring = 0;

        Map<Character, Integer> map = new HashMap<>(); 

        int left = 0; 
        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);
            if (map.containsKey(currentChar)) {
                left = Math.max(left, map.get(currentChar) + 1);
            }
            map.put(currentChar, right);
            longestLengthSubstring = Math.max(longestLengthSubstring, right - left + 1);
        }
        return longestLengthSubstring;
        

    }
}
