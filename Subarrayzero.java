import java.util.*;

public class Subarrayzero{
    public static void main(String args[]){
          int arr[]={-3,4,-3,-1,1};
        
        HashMap<Integer,Integer> map=new HashMap<>();
        
        int prefixsum=0;
        
        for(int i=0;i<arr.length;i++){
            
            int a=arr[i];
            
            prefixsum+=a;

            
            
            if(map.containsKey(prefixsum)){
                
                System.out.println("true");
                // return;
                
                
            }else{
                map.put(prefixsum,i);
            }

            if(prefixsum==0){
                System.out.println("true");
            }
            
        }
        System.out.println(map);
    }
}