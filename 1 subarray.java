//Subarray program
class Main {
    public static void main(String[] args) {
        int[] amt={49,79,99,199};
        for(int i=0;i<amt.length;i++){
            for(int j=i;j<amt.length;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(amt[k] + " ");
                }
            
            System.out.println();
        }
        }   
    }
}
