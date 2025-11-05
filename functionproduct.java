// public class productusingfunction{


//     public static int multiply(int a,int b){

//         return a*b;

//     }
//     public static void main(String arg[]){
//         int a=90;
//         int b=9;

//         int prod=multiply(a,b);
//         System.out.println(prod);

//         prod=multiply(10,20);

//         System.out.println(prod);



//     }
// }


// factorial method

import java.util.*;

public class factorial{



    public static int factorial(int n){
        int f=1;

        for(int i=1;i<=n;i++){

            f=f*i;

        }

        return f;
    }

    public static int binomial(int n,int r){

        int facn=factorial(n);
        int facr=factorial(r);
        int nmr=factorial(n-r);

        int result=facn/(facr*nmr);

        return result;

    }

    public static void main(String arg[]){

        int result=binomial(5,2);

        System.out.println(result);

        result=binomial(10,2);

        System.out.println(result);

   



    }


}
    // public static void main(String arg[]){




    //     Scanner sc=new Scanner(System.in);
    //     int n=sc.nextInt();

    //     System.out.print(factorial(n));
    // }
// }


// by using charcTER



// public class retfun{

//     public static void add(String a,double b,int c){

//         System.out.println("hello"+a);

//         System.out.println("he's age is"+ b);
//         System.out.println("sum of b+c id"+b+c);

//     }
//     public static void main(String arg[]){

//         String a="vinil";
//         double b=12.78;
//         int c=5;
//         add(a,b,c);
//     }
// }

