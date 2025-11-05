
import java.util.*;

public class function{


    public static int Add(int num1,int num2){

        int sum=num1+num2;

        return sum;

       

    }

    public static void main(String arg[]){

            Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();
            int sum=Add(a,b);

             System.out.print(sum);

            


       
    }


    
}