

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
 class Solution {
    public static int[] productExceptSelf(int arr[]) {
       
        int n = arr.length;
        int count[] = new int[n];
        
     
        count[0] = 1;
        for(int i=1;i<n;i++)
        {
            count[i] = count[i-1] * arr[i-1]; 
        }
        
        int product = 1;
        for(int i = n-1;i>=0;i--)
        {
            count[i] = product * count[i];
            product = product* arr[i];
        }
        
        return count;
    }
}