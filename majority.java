// public class majority{
//     public static void main(String args[]){
//         int arr[]={8,3,4,8,8,4,4,4,4};

//         int maxcount=0;
//         int index=0;
        
        
//         for(int i=0;i<arr.length-1;i++){
//             int count=1;
//             for(int j=i+1;j<arr.length;j++){

//                 if(arr[i]==arr[j]){
//                     count++;
//                 }

//             }

//             if(count>maxcount){
//                 maxcount=count;
//                 index=i;
//             }
//         }

//      if (maxcount > arr.length / 2) {
//             System.out.println("Majority element: " + arr[index]);
//         } else {
//             System.out.println("No majority element");
//         }
//     }
// }


// public class majority{
//     public static void main(String args[]){
//         int arr[]={8,3,4,4,4};

//         int maxcount=0;
//         int index=-1;

//         for(int i=0;i<arr.length;i++){
//             int j=i;
//             int count=0;

//             while(j<arr.length){

//                 if(arr[j]==arr[i]){
//                     count++;
//                 }

//                 j++;
                
//             }

//             if(count>maxcount){
//                 maxcount=count;
//                 index=i;

//             }
//         }
//         if(maxcount>arr.length/2){
//             System.out.print(arr[index]);
//         }
//     }
// }


// public class majority{
//     public static void main(String args[]){
//         int arr[]={2, 3, 1, 2, 3};


//         for(int i=0;i<arr.length-1;i++){
//             for(int j=i+1;j<arr.length;j++){

//                 if(arr[i]==arr[j]){
//                     System.out.println(arr[i]);
//                 }

//             }
//         }
//     }
// }

import java.util.ArrayList;
public class majority{
    public static void main(String args[]){
        int arr[]={2,3,1,2,3};

        // int arr[]={10,2,8,9,8,5,5,3,7,3};

        // int arr[]={3,1,2};
          ArrayList<Integer> list = new ArrayList<>();


        int i=0;
        int j=i+1;

        while(i<arr.length && j<arr.length){

            if(arr[i]!=arr[j]){
                j++;
            }else{

                list.add(arr[i]);
                i++;
                j=i+1;
                

            }

            if(j==arr.length){
                i++;
                j=i+1;
            }


        }
        System.out.print(list);
    }
}