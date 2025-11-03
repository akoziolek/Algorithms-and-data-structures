package Bridge;

public class Bridge {
    public static void drawBridge(int n){
        System.out.println("n=" + n);

        if(n>0) {
            for(int i=0; i<n; i++){
                if((i+2)%n==0){
                    drawX(n);
                }
                else{
                    drawLine();
                    drawMiddle(n, i);
                    drawLine();
                }
                System.out.println();
            }
        }
        System.out.println();
    }

    public static void drawX(int n){
        for(int i=0; i<2*n-1; i++){
            System.out.print("X");
        }
    }

    public static void drawLine(){
        System.out.print("I");
    }

    public static void drawMiddle(int n, int row){
        for(int i=0; i<2*n-3; i++){
            if(row>0 && row<n-2 && i+1==row){
                System.out.print("\\");
            }
            else if(row>0 && row<n-2 && 2*n-3-i==row){
                System.out.print("/");
            }
            else{
                System.out.print(" ");
            }
        }
    }

}
