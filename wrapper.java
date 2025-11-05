public class wrapper{
    public static void main(String args[]){
        String s = "123";
        int num = Integer.parseInt(s);    // String → int
        String bin = Integer.toBinaryString(10); // decimal → binary
        System.out.println(num + " " + bin); // Output: 123 1010
    }
}