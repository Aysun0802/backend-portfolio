package shape;
public class For {
        public static void main(String[] args) {
        int sutun=21;
        int setir=11;
       // int j=sutun/2;
        for (int i = 1; i<setir; i++) {         
            for (int j = i; j < setir; j++){
                  System.out.print(" ");
             }
            // double j= sutun/2;
            // while (j>i+1) { 
            //     System.out.print(" ");
            //     j--;
            // }
           
            for (int k = 0; k<(2*i-1); k++) {
                  System.out.print("#");
            }
         System.out.println();
        }
    }
    
}
