import java.util.*;
class Demo{
    public static void main(String[] args) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int[] arr = {1,2,2,3,3,3,4,4};
        for(int i =0;i<arr.length;i++){
            hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
        }
        int max_freq = 0;
        int second_max_freq = 0;  
        int result = 0; 
        int max_ele = 0; 
        for(int key: hm.keySet()){
            
            if(hm.get(key)>max_freq){
                second_max_freq = max_freq;
                max_freq = hm.get(key);
                result = max_ele;
                max_ele = key;
            }
            else if(hm.get(key)<max_freq && hm.get(key)>second_max_freq){
                second_max_freq = hm.get(key);
                result = key;
            }
        }
        System.out.println("Second highest frequency element: " + result);
    }
}