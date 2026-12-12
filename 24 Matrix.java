//*Printing Row
import java.util.*;

public class Main {
    public static void main(String[] args) {
       int[][] arr={{1,2,3},
                    {4,5,6},
                    {7,8,9}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
        }
    }
}


//OUTPUT: 1 2 3 4 5 6 7 8 9 

//Printing Column
import java.util.*;

public class Main {
    public static void main(String[] args) {
       int[][] arr={{1,2,3},
                    {4,5,6},
                    {7,8,9}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[j][i]+" ");
            }
        }
    }
}

//OUTPUT: 1 4 7 2 5 8 3 6 9 


//Printing Diagonal values
import java.util.*;

public class Main {
    public static void main(String[] args) {
       int[][] arr={{1,2,3},
                    {4,5,6},
                    {7,8,9}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(i==j){
                    System.out.print(arr[i][j]+" ");
                }
            }
        }
    }
}

//OUTPUT: 1 5 9
