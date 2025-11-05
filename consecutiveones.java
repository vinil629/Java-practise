// public class consecutiveones{
//     public static void main(String args[]){
//         int arr[]={1,1,1,1,1,1,1,1,1,0,1,1,1,0,1,1,1,1,1,1,1};
//         int count=0;
//         int maxones=0;
//         for(int i=0;i<arr.length-2;i++){
//             if(arr[i]==1){
//                  count=1;
//                 for(int j=i+1;j<arr.length;j++){
//                     if(arr[i]==arr[j]){
//                         count++;
                        

//                     }else{
                      
                       
//                         count=0;

//                     }

//                      maxones=Math.max(count,maxones);
//                 }
//             }

//         }

//         System.out.println(maxones);
//     }
// }


// Efficient approach


public class ones{
    public static void main(String args[]){
        int arr[]={0,1,1,0,1,1,1,0,1,1,1,1,1,1,1};
        int count=0;
        int maxcount=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]!=1){
                count=0;
            }else{

                 count++;
            maxcount=Math.max(count,maxcount);

            }
           

        }

        System.out.print(maxcount);
    }
}