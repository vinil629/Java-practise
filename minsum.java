import java.util.*;

public class minsum{
    public static void main(String args[]){
        int arr[]={5,3,1,8,4,2};

        Arrays.sort(arr);

        int sum=0;

        for(int i=0;i<arr.length;i+=2){
            if(i+1<arr.length){
                sum+=Math.min(arr[i],arr[i+1]);
            }else{
                sum+=arr[i];
            }
        }

        System.out.println(sum);
        
       
    }
}