import java.util.HashSet;

class Solution {
 
     static boolean isIsogram (String data) {
            HashSet<Character, Integer> map = new HashSet<>();
          data=data.toLowerCase();
        for(c:toCharArray){
            if(c<'a' || c>'z') continue;
            map.put(c,map.getOrDefault(c,0)+1);
            if(map.get(c)>1) return false;
            else if(c1==c2){
                return true;
            }
            else
            {
                return false;
            }
        }     
    }
