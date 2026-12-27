public class Pattern8 {
    static void main(String[] args) {
        for(int i =0;i<=9;i++){
            for(int j=0;j<i;j++){    //space
                    System.out.print(" ");
                }
            for(int j=1;j<9-2*i;j++) {  //stars
                System.out.print("*");
            }
            System.out.println();
        }
    }
}