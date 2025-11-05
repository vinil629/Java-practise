import java.util.*;
public class Longestsubarr{
    public static void main(String args[]){
        int arr[]={8,3,1,5,-6,6,2,2};

        int sum=4;

        HashMap<Integer,Integer> map=new HashMap<>();


        int prefixsum=0;

        int maxlength=0;

        for(int i=0;i<arr.length;i++){
            prefixsum+=arr[i];

            if(prefixsum==sum){
                maxlength=i+1;
            }

            if(map.containsKey(prefixsum-sum)){

                maxlength=Math.max(maxlength,i-map.get(prefixsum-sum));

            }

            if(!map.containsKey(prefixsum)){
                map.put(prefixsum,i);
            }
        }

        System.out.println(maxlength);
        System.out.println(map);



    }
}