import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50,60,70};
        int target=50;
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int mid=(right+left)/2;
            if(arr[mid]==target){
                System.out.println("Found at "+mid);
                break;
            }else if(arr[mid]<target){
                left= mid+1;
            }else{
                right=mid-1;
            }
        }
        if(left>right){
            System.out.print("Not Found");
        }
    }
}


//output: Found at 4
