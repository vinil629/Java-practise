import java.util.*;

public class sorted{
    public static void main(String args[]){

        // int arr[]={2,2,3,3,5};
        int arr[]={10,10,10,25,30,30};

        int i=0;
        
         ArrayList<Integer> numbers = new ArrayList<Integer>();

        
        

        while(i<arr.length){


           int count=1;

           while(i+1<arr.length && arr[i]==arr[i+1]){
            count++;
            i++;
           }

           numbers.add(count);
           i++;

        }

        System.out.println(numbers);

    }
}