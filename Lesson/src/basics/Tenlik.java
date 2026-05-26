package basics;
public class Tenlik {
    public static void main(String[] args) {
        int a=2;
        int b=3;
        int c=4;
         //double c= Math.sqrt(Math.pow(a, 2)+Math.pow(b, 2));
         //System.out.println(c);
         double d= Math.pow(b, 2)-4*a*c;
         double suret1 = -b + Math.pow(d,0.5);
         double suret2 = -b - Math.pow(d,0.5);
         double mexrec = 2*a;
         System.out.println(suret1/mexrec);
         System.out.println(suret2/mexrec);
    }
}
