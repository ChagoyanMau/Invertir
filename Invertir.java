public class Invertir {
    
    public static void invertir(String s) {
        if (s.length() > 0) {
            invertir(s.substring(1));
            System.out.print(s.substring(0, 1));
        }
    }
    public static void main(String[] args) {
        invertir("Mauricio");
    }
}

