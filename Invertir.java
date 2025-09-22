public class Invertir {
    
    public static void invertir(String word) {
        if (word.length() > 0) {
            invertir(word.substring(1));
            System.out.print(word.substring(0, 1));
        }
    }
    public static void main(String[] args) {
        invertir("Mauricio");
    }
}

