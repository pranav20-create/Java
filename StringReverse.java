public class StringReverse {
    public static void main(String[] args) {
        String str = "Hello World";
        String reversed = reverseString(str);
        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reversed);
    }
    
    public static String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }
}