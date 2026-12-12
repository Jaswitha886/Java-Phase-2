// to find the index for the target value

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50,60};
        int target=40;
        int index= -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                break;
            }
        }if(index==-1){
            System.out.print("Not found");
        }else{
            System.out.print("Found at "+index);
        }
    }
}



//output: Found at 3
