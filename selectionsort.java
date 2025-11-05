// public class selectionsort{
//     public static void main(String args[]){
//         int arr[]={5,4,1,2,3};

//         for(int i=0;i<arr.length-1;i++){
//             int min=i;
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[min]>arr[j]){
//                     min=j;
//                 }
//             }

//             int temp=arr[min];
//             arr[min]=arr[i];
//             arr[i]=temp;
//         }


//         for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }


public class Selection{
    public static void main(String args[]){
        int arr[]={5,4,3,2,1};

        for(int i=0;i<arr.length-1;i++){
            int minindex=i;
            for(int j=i;j<arr.length;j++){

                if(arr[j]<arr[minindex]){
                    minindex=j;
                }


            }

            // System.out.print(minindex);
            
           if (minindex != i) {
                int temp = arr[minindex];
                arr[minindex] = arr[i];
                arr[i] = temp;
            }






        }


        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}