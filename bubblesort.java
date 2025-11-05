// public class bubblesort{
//     public static void main(String args[]){
//         int arr[]={5,4,1,2,3};
//         int n=arr.length;


//         for(int i=0;i<n;i++){
//             for(int j=0;j<n-i-1;j++){
//                  if(arr[j]>arr[j+1]){
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }

//             }
//         }



//           for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }

        
        

       



//     }
// }

 // for(int i=0;i<arr.length;i++){

        //     for(int j=i+1;j<n;j++){
        //         if(arr[j]<arr[i]){
        //             int temp=arr[j];
        //             arr[j]=arr[i];
        //             arr[i]=temp;
        //         }
        //     }
            
            
        // }

        // for(int i=0;i<arr.length;i++){
        //     System.out.println(arr[i]);
        // }


        public class bubblesort{
            public static void main(String args[]){
                int arr[]={10,2,8,7};
                int n=arr.length;


                for(int i=0;i<n;i++){
                    for(int j=0
                    ;j<n-i-1;j++){
                        if(arr[j]>arr[j+1]){
                            int temp=arr[j];
                            arr[j]=arr[j+1];
                            arr[j+1]=temp;
                        }
                    }
                }

                for(int i=0;i<n;i++){
                    System.out.println(arr[i]);
                }




                
            }
        }