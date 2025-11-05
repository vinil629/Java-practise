// public class rotate{


    // public static int[] rotateone(int[] arr){
       
        
    // }
    // public static void main(String arg[]){
    //     System.out.print("hello");
    //     int arr[]={4,2,9,6,5,8};

    //      int temp=arr[0];
    //     int n=arr.length;

    //     for(int i=0;i<n-1;i++){
    //         arr[i]=arr[i+1];
    //         
    //     }

    //     arr[n-1]=temp;

    //      for(int i=0;i<n;i++){
    //         System.out.println(arr[i]+" ");
    //      }


        //  rotateone(arr);

        //  System.out.println(java.util.Arrays.toString(res)); 



        // rotate by d elements
// public class rotate{

//         public static void main(String args[]){
//             int [] arr={1,2,3,4,5};
//             // int temp=arr[0];
//             int d=2;

//           int start=0;
//           int end=arr.length-1;

//           while(start<end){
//           int temp=arr[start];
//           arr[start]=arr[end];
//           arr[end]=temp;

//             start++;
//             end--;
//           }

//           int k=0;
//           int j=d;

//           while(k<=j){
//             int temp=arr[k];
//             arr[k]=arr[j];
//             arr[j]=temp;

//             k++;
//             j--;
//           }

//          int h=arr.length-d;
//          int s=arr.length-1;

//          while(h<s){
//             int temp=arr[h];
//             arr[h]=arr[s];
//             arr[s]=temp;

//             h++;
//             s--;
//          }
         

//           for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]+" ");
//          }

//       }

      

// }


// public class rotate{
//     public static void main(String args[]){
//         int arr[]={1,2,3,4,5};
//         int d=2;

//         int j=d+1;

//         for(int i=0;i<=d;i++){
//             int temp=arr[i];
//             arr[i]=arr[d];
//             arr[j]=arr[i];
//             d++;
           
//         }


//          for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]+" ");
//          }

//     }
// }
   

//    public class RotateArray {
//     public static void reverse(int[] arr, int start, int end) {
//         while (start < end) {
//             int temp = arr[start];
//             arr[start] = arr[end];
//             arr[end] = temp;
//             start++;
//             end--;
//         }
//     }
public class rotate{

    public static void rotate(int [] arr,int start,int end ){


        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

    }


    

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int d = 2;
        int n=arr.length;
       rotate(arr,0,d-1);

       rotate(arr,d,n-1);

       rotate(arr,0,n-1);
        
        // Print the rotated array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}


// public class rotateArr{

//     public static void main(String args[]){
//         int arr[]={1,2,3,4,5};
//         int n=arr.length;

//         int d=2;

//          for (int i = 0; i < d; i++) {
//             int temp = arr[0];
//             for (int j = 0; j < n - 1; j++) {
//                 arr[j] = arr[j + 1];
//             }
//             arr[n - 1] = temp;
//         }
        
//         // Print the rotated array
//         for (int i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }

//     }
     


       



           



        


      

        



    
