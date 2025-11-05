import java.util.*;

public class Firstrepchar{
    public  static void main(String args[]){
        String s="cabbad";
     
     int res=Integer.MAX_VALUE;
     HashMap<Character,Integer> map=new HashMap<>();
     
     for(int i=0;i<s.length();i++){
         
         char sc=s.charAt(i);
         
         
          if(map.containsKey(sc)){
             
             int k=map.get(sc);
           
             if(k<res){
                
                 res=k;
             }
            
         }
         
         if(!map.containsKey(sc)){
             map.put(sc,i);
         }
         
        
         
     }
     System.out.println(res);
    }
}