
import java.util.*;
public class Firstnonrep{
        static final int CHAR=256;
    public static void main(String args[]){

        // String s="abccbacz";

        // int []count=new int[CHAR];

        // for(int i=0;i<s.length();i++){
        //     count[s.charAt(i)]++;
        // }

        // for(int j=0;j<s.length();j++){
        //          if(count[s.charAt(j)]==1){
        //             System.out.println(j);
        //             break;
        //          }
        // }


         String s="abccbacz";

         int []fi=new int[256];

         Arrays.fill(fi,-1);




         for(int i=0;i<s.length();i++){

            if(fi[s.charAt(i)]==-1){
                fi[s.charAt(i)]=i;
            }else{

                fi[s.charAt(i)]=-2;
                
            }



         }

         int res=Integer.MAX_VALUE;

         for(int i=0;i<CHAR;i++){

            if(fi[i]>=0){
                res=Math.min(res,fi[i]);
            }



         }
            //  return (res==Integer.MAX_VALUE)
            System.out.println(res);


       
    }
}