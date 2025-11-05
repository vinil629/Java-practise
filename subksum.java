// public class subksum{
//     public static void main(String args[]){
//         int arr[]={10,5,-2,20,1};
//         int k=3;

//         int max=Integer.MIN_VALUE;
        

//         for(int i=0;i+k-1<arr.length;i++){
//             int currsum=0;
//             for(int j=0;j<k;j++){

//                 currsum+=arr[i+j];
//                   max=Math.max(currsum,max);

//             }
          
//         }

//         System.out.println(max);

//     }
// }

// public class subksum{
//     public static void main(String args[]){
//         int arr[]=  {100, 200, 300, 400};
//         int k=3;

//         int curr_sum=0;
        
//         int n=arr.length;

//         for(int i=0;i<k;i++){

//             curr_sum+=arr[i];





//         }

//         int max_sum=curr_sum;

//         // int max=Integer.MAX_VALUE;


//         for(int i=k;i<n;i++){

//             curr_sum+=arr[i]-arr[i-k];

//             max_sum=Math.max(curr_sum,max_sum);

          


//         }
//         System.out.print(max_sum);
//     }
// }

// subarray sum with given sum

public class subksum{
    public static void main(String args[]){
        int arr[] = {10,2,-2,-20,10};
    int sum = -10;
    int curr_sum = 0;
    int j = 0;
    boolean found = false;
    int count=0;

    for (int i = 0; i < arr.length; i++) {
        curr_sum += arr[i];

        while (sum < curr_sum&& j <= i) {
            curr_sum -= arr[j];
            j++;
        }

        if (curr_sum == sum) {
            System.out.println("found");
            found = true;

            count++;
        }
    }

   System.out.print(count);
    

        }
     
        
}


