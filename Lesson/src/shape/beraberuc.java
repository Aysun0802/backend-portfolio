package shape;
public class beraberuc {
    public static void main(String[] args) {
        int hundurluk = 5;
        for (int i = 1; i < hundurluk+1; i++) {
            //System.out.print((hundurluk-i)*" "+ (2*i-1)*"#");
             System.out.println(" ".repeat(hundurluk-i)+ "#".repeat(2*i-1));
        }
        //System.out.println();
    }
}
