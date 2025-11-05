
import java.util.*;
public class Subarrequ{
    public static void main(String args[]){
        int arr[]={0,1,0,1,1,0,};

        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                arr[i]=-1;
            }
        }

        HashMap<Integer,Integer> map=new HashMap<>();

        int prefixsum=0;

        int n=arr.length;

        int maxlength=0;


        for(int i=0;i<arr.length;i++){

            prefixsum+=arr[i];


            if(map.containsKey(prefixsum+n)){

                maxlength=Math.max(maxlength,i-map.get(prefixsum+n));



            }else{
                map.put(prefixsum+n,i);
            }

        }

        System.out.println(maxlength);
    }
}