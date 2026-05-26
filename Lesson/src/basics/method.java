package basics;
public class method {
    public static void main(String[] args) {
        int x=5;
        int y=0;
        System.out.println(sum(x, y));
        System.out.println(cixma(x, y));
        System.out.println(vurma(x, y));
        System.out.println(bolme(x, y));
    }
    public static int sum(int x, int y){
        return x+y;
    }
    public static int cixma (int x, int y){
        
            return x-y;
    }
    public static int vurma (int x, int y ){
        return x*y;
    }
    public static double bolme( double x, double y){
        if(y==0){
            System.out.println("sifira bolme yoxdu");
        }
        return x/y;
    }
}

