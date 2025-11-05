
import java.util.*;

public class statements{

    public static int[] delete(int[] arr,int key){

         for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                arr[i]=arr[i+1];

            }
        }

        return arr;


    }

    public static void sort(int [] num){
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<num.length;i++){
            if(num[i]>max){
                max=num[i];
            }


            if(num[i]<min){
                min=num[i];
            }
        }

      System.out.println("(" + min + "," + max + ")");

    }
    public static void main(String arg[]){

        int [] arr={1,2,9,8,7,6};

        int key=9;

        sort(arr);

        // int [] res=delete(arr,key);

   

       
        

        // Scanner age=new Scanner(System.in);

        // int vinil=age.nextInt();

        // if(vinil>=9){
        //     System.out.println("vinil is above 9 , he is "+ vinil);
        // }
        // else{
        //     System.out.print("vinil is less than 9 he is just "+ vinil);
        // }

    }
}



// income tax calculator

// public class incometax{
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);

//         int  income =sc.nextInt();

//         int tax;

//         if(income<5){

//             tax=0;

            
//         }else if (income<15 && income>5){
//             tax=(int) (income*0.2);
//         }else{
//             tax=(int)(income*0.3);
//         }


//         System.out.print(tax);
//     }
// }