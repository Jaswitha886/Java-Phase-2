// Online Java Compiler (Editor)
// Write and run Java online using this editor.
//pivot element is an element which has equal sum on both sides
import java.util.*;
public class demo {
    public static void main(String[] args) {
        int[] arr={53,99,100,200,45};
        long total=0;
        long leftSum=0;
        for(int value:arr){
            total=total+value;
        }
        int pivot=-1;
        for(int i=0;i<arr.length;i++){
            long rightSum=total-leftSum-arr[i];
            if(rightSum==leftSum){
                pivot=i;
                break;
            }
            leftSum=leftSum+arr[i];
        }
        
        System.out.println("Pivot Index: "+pivot); 
}
}
