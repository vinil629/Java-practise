import  java.util.*;

public class loop{

    public static int looping(int [] num){
         
        int count=0;

        for(int i=0;i<num.length;i++){
            if(num[i]>0){
                System.out.println(num[i]);

                count++;
                return count;

            }
        }
        return 0;
       
    }
    public static void main(String arg[]){
        int num[]={1,2,3,4};
        System.out.println(looping(num));

       

        // Scanner sc=new Scanner(System.in);

        // int n=sc.nextInt();

        // int counter=0;
        // int sum=0;

        // while(counter<=n){

        //     sum+=counter;

        //     counter++;
            
        // }

        // System.out.println("sum of n numbers is "+ sum);


        // System.out.println("while is stopped");

        

    }
}