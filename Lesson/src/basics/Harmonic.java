package basics;
public class Harmonic{
    public static void main(String[] args) {
        int[] list = {60 , 40, 38, 72};
        double a=0;
        for (int i = 0; i < list.length; i++) {
           a= a+ 1.0 /list[i];
        }
        double H=list.length / a;
        System.out.println(H);
    }
}