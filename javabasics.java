import java.util.*;

public class javabasics{
    public static void main( String arg[]){

        Scanner sc=new Scanner(System.in);

        // int a=sc.nextInt();
        // int b=sc.nextInt();

        // int sum=a+b;

        // System.out.println(sum);



        // area of circle


        // float rad=sc.nextFloat();

        // float area=3.14f*rad*rad;

        // System.out.println(area);

        /*

        tyope conversion
        
        */ 

        // double b=sc.nextFloat();

        // System.out.println(b);


        // type casting




        // float b=sc.nextFloat();

        // int a= (int) b;

        // System.out.println(a);





        // System.out.print("hello world");

       int x = 121;
String str = String.valueOf(x);

System.out.println(str);
int[] arr = new int[str.length()];

for (int i = 0; i < str.length(); i++) {
    arr[i] = str.charAt(i) - '0';  // convert char to int
}

// Output
for (int num : arr) {
    System.out.print(num + " ");  // 1 2 1
}






    }
}