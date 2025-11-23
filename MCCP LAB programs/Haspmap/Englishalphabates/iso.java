

class Solution {

    static boolean isIsogram(String data) {
        data = data.toLowerCase();
        int[] count = new int[26];

        for (char c : data.toCharArray()) {
            if (c < 'a' || c > 'z') continue; 
            count[c - 'a']++;
            if (count[c - 'a'] > 1) return false;
        }

        return true; 

        
    }
}