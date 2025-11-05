// public class Binarysearch{


//     public static void binary(int arr[],int k ){

//         int start=0;
//         int end=arr.length-1;

        
        
//         while(start<=end){
           
            
//             int mid=start+(start+end)/2;

            
            
           


            

//         }

       



//     }
//     public static void main(String arg[]){

//         // int number[]={1,2,3,4,5,6,7,8,9,10};
//         int arr[]={1,2,2,3,3,4};

//         int k=2;

//         binary(arr,k);
//     }
// }

// public class count1s{
//     public static void main(String args[]){
//         int arr[]={0,0,1,1,1,1,1,1};
//         int n=arr.length;

//         int start=0;
//         int end=arr.length-1;

//         while(start<=end){
//             int mid=start+(end-start)/2;

//             if(arr[mid]==0){
//                 start=mid+1;
//             }else {
//                 if(mid ==0 || arr[mid-1]==0){
//                     System.out.println(n-mid);
//                     break;
//                 }else{
//                     end=mid-1;
//                 }
//             }
//         }
//     }
// }

// square of x


// public class Binarysearch{
//     public static void main(String args[]){
//         int x=2147395599;

//         int start=0;
//         int high=x;
//         int ans=-1;

//         while(start<=high){
//             int mid=start+(high-start)/2;

//             int msq=mid*mid;

//            if(msq==x){
//             System.out.print(mid);
           
//            }else if(msq>x){
//             high=mid-1;
//            }else{
//             start=mid+1;
//             ans=mid;
//            }


//         }

//         System.out.println(ans);
        
//     }
// }

public class binarysearch{
    public static void main(String args[]){
        int arr[]={5,10,20,15,17,14};

        for(int i=1;i<arr.length-1;i++){
            if(arr[i]>arr[i-1] && arr[i]>arr[i+1]){
                System.out.print(arr[i]+" ");
            }
        }
    }
}