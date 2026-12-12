import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a= {9,11};
        int[] b={10,12};
        if(a[1]>=b[0] && b[1]>=a[0]){
            int start=Math.min(a[0],b[0]);
            int end = Math.max(a[1],b[1]);
            System.out.print(start+ " "+end);
        }else{
            System.out.print("No overlap");
        }
    }
}
