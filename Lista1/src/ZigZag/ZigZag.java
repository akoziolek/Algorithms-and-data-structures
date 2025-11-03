package ZigZag;

public class ZigZag {

    public static void drawX(int l){
        for(int i=0; i<l; i++){
            System.out.print("X");
        }
        System.out.println();
    }

    public static void drawSpace(int l, int row){
        l--;

        if((row/l)%2==0){
            for(int i=0; i<row%l; i++) {
                System.out.print(" ");
            }
        }
        else{
            for(int i=0; i<l-row%l; i++) {
                System.out.print(" ");
            }
        }
    }

    public static void drawZigZag(int n, int l){
        System.out.println("l=" + l + " n=" + n);

        if(l>1) {
            for (int i=0; i < n; i++) {
                drawSpace(l, i);
                drawX(l);
            }
        }
        else if(l==1){
            for(int i=0; i<n; i++){
                if(i%2!=0){
                    System.out.print(" ");
                }
                System.out.println("X");
            }
        }
        System.out.println();

    }
}
