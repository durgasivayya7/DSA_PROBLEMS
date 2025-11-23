package LinkedHashMap;

import java.util.HashMap;
import java.util.Map;

public class FrequeencyofArr {
    public static void main(String[] args) {
        Map<Integer,Integer> map = new HashMap<>();
        int arr[] = {2,2,5,3,7,8,9,5,1,8,4};
        int k = 2;

        for(int num : arr){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        System.out.println("Elements occurring " + k + " times:");
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() == k){
                System.out.println(entry.getKey());
            }
        }
    }
}