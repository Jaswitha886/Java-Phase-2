import java.util.*;
import java.util.HashMap;
import java.util.Map;
public class Test {
    public static void main(String[] args) {
        int[] nums={1,2,1,3,2,1};
        Map<Integer,Integer> map= new HashMap<>();
        for(int num:nums){
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }else{
                map.put(num,1);
            }
        }
        System.out.println(map);
        
    }
}


//output= {1=3, 2=2, 3=1}
