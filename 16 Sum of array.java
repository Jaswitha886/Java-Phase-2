class Main {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int sum=0;
        for(int num:arr){
            sum=sum+num;
            System.out.print(sum+ " ");
        }
    }
}


//Output: 2 6 12 20 30 

/// Sum of elements using hashset
import java.util.*;
import java.util.Set;

public class Test {
	public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();

        hs.add(2);
        hs.add(4);
        hs.add(6);
        hs.add(8);
        hs.add(10);
        int sum=0;
        for (Integer num : hs) {
            sum += num;
        }
        System.out.println("Sum: " + sum);

        System.out.println("HashSet Size: " + hs.size());
        System.out.println("Elements in HashSet: " + hs);
		
	}
}
