public class Pattern7 {
    static void main(String[] args) {
        for(int i=1;i<=4;i++){
            for(int j=1;j<=4-i;j++){  //spaces
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){  //stars
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
