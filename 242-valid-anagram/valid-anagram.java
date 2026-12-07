class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        
        int[] count = new int[26]; // For 'a' to 'z'
        
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;  // Add for s
            count[t.charAt(i) - 'a']--;  // Subtract for t
        }
        
        // Check if all counts are zero
        for (int c : count) {
            if (c != 0) return false;
        }
        
        return true;
    }
}