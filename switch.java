
import java.util.*;

// public class swi{
//     public static void main(String arg[]){

       

//         // Scanner sc=new Scanner(System.in);


//         // System.out.println("enter a value");


//         //  int a=sc.nextInt();

//         //  System.out.println("enter b value");

//         //  int b=sc.nextInt();


//         //  System.out.println("enter operation ");



//         // int num=sc.nextInt();

//         // switch(num){
//         //     case 1:
//         //         System.out.println(a+b);
//         //         break;

//         //     case 2:
//         //         System.out.println(a-b);
//         //         break;


//         //      case 3:
//         //         System.out.println(a/b);
//         //         break;

//         //      case 4:
//         //         System.out.println(a%b);
//         //         break;

//         //     default:
//         //         System.out.println("enter the correct value");              


//         // }

        




//     }
// }


import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();
        System.out.print("Enter operation (+, -, *, /, %): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+' -> System.out.println("Result: " + (a + b));
            case '-' -> System.out.println("Result: " + (a - b));
            case '*' -> System.out.println("Result: " + (a * b));
            case '/' -> System.out.println(b != 0 ? "Result: " + (a / b) : "Cannot divide by zero");
            case '%' -> System.out.println(b != 0 ? "Result: " + (a % b) : "Cannot divide by zero");
            default -> System.out.println("Invalid operator");
        }
    }
}
