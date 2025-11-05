import java.util.*;

class Main {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
       int[] arr = {1, 2, 3, 4, 5};
List<Integer> list = new ArrayList<>();
int index=0;
int n=arr.length;
subsequence(arr,list,index,n);


        
    }
    
    static void subsequence(int[] arr, List<Integer> list, int index, int n) {
        
        if(index==n){
            System.out.println(list);
            return;
        }
        
        
        list.add(arr[index]);
        subsequence(arr,list,index+1,n);
        list.remove(list.size() - 1);
        subsequence(arr,list,index+1,n);
        
        
        
    }
    
        
}