// public class arraylead{
//     public static void main(String args[]){
//         int arr[] ={7,10,4,10,6,5,2};
//         boolean greater;
//         for(int i=0;i<arr.length;i++){

//             greater=false;
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[j]<arr[i])
//                 {
//                     greater=true;
                    

//                 }else{
//                     greater=false;
//                     break;
//                 }
//             }
//             if(greater)
//             {
//                 System.out.println(arr[i]);
//             }

            


           
//         }
//     }
// }

// import java.util.*;
// public class arraylead{
//     public static void main(String args[]){
//         int arr[]={16, 17, 4 ,3 ,5, 2};
// ArrayList<Integer> numbers = new ArrayList<Integer>();
        

//         int n=arr.length;

//         int maxele=arr[n-1];

//         for(int i=n-2;i>=0;i--){

//             if(arr[i]>maxele){
//                 maxele=arr[i];

//                numbers.add(maxele);
//             }

//         }
//         Collections.reverse(numbers);



//         System.out.println(numbers);
//     }
// }


// public class findduplicate{
//     public static void main(String args[]){
//         int arr[]= {2, 3, 1, 2, 3};
//         ArrayList<Integer> numbers = new ArrayList<Integer>();


//         int i=0;
//         int j=0;

        
//             while (i < arr.length - 1) {
//     j = i + 1;
//     if (arr[i] != arr[j]) {
//         System.out.println("hello");
//         j++;
//     } else {
//         numbers.add(arr[i]);
//         i++;
//     }


//         }

//         System.out.print(numbers);
//     }
// }


// public class missing{
//     public static void main(String args[]){
//         int arr[]={1 ,2, 3, 5};

//          int n=arr.length+1;
        
//         int totalsum=n*(n+1)/2;

//         System.out.println(totalsum);
        
//         int sum=0;
        
//         for(int i=0;i<arr.length;i++){
            
//             sum+=arr[i];
            
//         }
        
//         int missingnum=totalsum-sum;
        
//         System.out.println(missingnum);
//     }
// }

// public class jumps{
//     public static void main(String args[]){
//         int [] arr={1 ,3, 5, 8, 9, 2, 6, 7, 6, 8, 9};

//         // int [] arr={1, 4, 3, 2, 6, 7};

//          int count=0;
        
//         int i=0;
        
//         while(i<arr.length-1){

//              count++;
//             System.out.println("i'm in");
            
//             i+=arr[i];
//         }
        
//     }
// }

public class maxdiff{
    public static void main(String args[]){
        // int arr[]={2,3,10,6,4,8,1};
        int arr[]= {7, 9, 5, 6, 3, 2};
        int maxdiff=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<=arr.length-1;j++){
                int diff=arr[j]-arr[i];

                if(diff>maxdiff){
                    maxdiff=diff;
                }
            }
        }

        System.out.println(maxdiff);
    }
}