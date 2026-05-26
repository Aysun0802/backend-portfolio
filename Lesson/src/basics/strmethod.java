package basics;


public class strmethod {
    public static void main(String[] args) {
        String phone = "+994519856712";
        // 1. Olke kodunu qaytar : +994
        // 2. +'u 0 ile deyisdirin
        // 3. +994 ile bayslayib baslamadigini yoxlayin
        // 4. Norme uzunlugunun duzgun olub olmadinigini yoxlayin
        // 5. Bu formaya cevirin : +994 51 985 67 12
        // 6. Bu formaya cevirin : +994 51-985-67-12
        String phone2 = "+994127891212";
        // 7. phone == phone2
        String name1 = "thomas";
        String name2 = "THOMAS";
        // 8. name1 == name2, case-insensitive
        double pi = 3.1415926368;
        // 9. 3.14 vergulden 5 eded sonrasi
        System.out.println(phone.substring(0, 4));
        System.out.println(phone.replace("+", "0"));
        boolean starts = phone.startsWith("+994");
        System.out.println(starts);
        //boolean correctLength = phone 
        System.out.println();
    }
    
}
