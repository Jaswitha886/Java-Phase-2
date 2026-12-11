// hash set is used to remove duplicate elements easily
import java.util.*;
import java.util.Set;

public class Test {
    public static void main(String[] args) {
        int[] nums={1,2,1,3,2,1,4};
        Set<Integer> set= new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        System.out.println(set);
        
    }
}

//output: [1, 2, 3, 4]
