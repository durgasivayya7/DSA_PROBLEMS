import java.util.*;
class Solution {
 
     static boolean isIsogram(String data) {
         HashMap<Character, Integer> map = new HashMap<>();
         data = data.toLowerCase();
         for (char c : data.toCharArray()) {
             if (c < 'a' || c > 'z') continue; 
             map.put(c, map.getOrDefault(c, 0) + 1);
             if (map.get(c) > 1) return false;
         }
         return true; 
      }
 }