//Merging two sorted arrays and sorting them

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a={10,30,50};
        int[] b={20,40,60,80};
        int i=0,j=0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j]){
                System.out.print(a[i]+ " ");
                i++;
            }else{
                System.out.print(b[j]+ " ");
                j++;
            }
        }
        while(i<a.length){
            System.out.print(a[i]+ " ");
            i++;
        }
        while(j<b.length){
            System.out.print(b[j]+ " ");
            j++;
        }
    }
}

// OUTPUT: 10 20 30 40 50 60 80
