// public class Subarray{
//     public  static void main(String arg[]){
//         int [] numbers={2,4,6,8,10};

//         for(int i=0;i<numbers.length;i++){
//             int start=i;

//             for(int j=i;j<numbers.length;j++){
//                 int end=j;

//                 for(int k=start;k<=end;k++){
//                     System.out.print(numbers[k]+" ");
//                 }

//                 System.out.println();
//             }
//             System.out.println();
//         }
//     }
// }


// public class sortedarray{

//     public static boolean sorted(int [] arr){

//          boolean isSorted=true;

//         for(int i=0;i<arr.length-1;i++){

           
//            if(arr[i]>arr[i+1]){
//             isSorted=false;
//            }
//         }

//         return true;

//     }

//     public static void main(String arg[]){
//         int arr[]={2,5,8,9};

//         System.out.println(sorted(arr));

       
//     }

// }


// public class reverse{

    // public static int[] reverse(int [] arr){
    //     int n=arr.length-1;

    //     int j=n;

    //     for(int i=0;i<=Math.sqrt(n);i++){
    //         int temp=arr[i];
    //         arr[i]=arr[j];
    //         arr[j]=temp;

    //         j--;


    //     }

    //     return arr;
    // }

//     public static int[] reverse(int[] arr){

//         int start=0;
//         int end=arr.length-1;

//         while(start<end){
//             int temp=arr[start];
//             arr[start]=arr[end];
//             arr[end]=temp;

//             start++;
//             end--;
//         }

//         return arr;
//     }
//     public static void main(String[] args){
//         int arr[]={20,9,4,3,7};
//         int res[]=reverse(arr);

//         for(int i=0;i<res.length;i++){
//             System.out.print(res[i]+" ");
//         }

//              System.out.println(java.util.Arrays.toString(res));
//     }
// }



// public class duplicate{

//     public static int[] removeduplicates(int[] arr){

//         if(arr.length==0) return new int[0];

//           int j=0;


//         for(int i=1;i<arr.length;i++){
//             if(arr[i]!=arr[j]){
//                 j++;
//                 arr[j]=arr[i];
//             }
//         }


//          int[] result = new int[j + 1];
//         for (int i = 0; i <= j; i++) {
//             result[i] = arr[i];
//         }

//         return result;

        

//     }
//     public static void main(String args[]){
//         int [] arr={10,20,20,30,30,30};

//         int [] res=removeduplicates(arr);

      
// System.out.println(java.util.Arrays.toString(res));  


      
//     }
// }


// public class Subarray{
//     public static void main(String args[]){
//         int arr[]={-2, -3, 4, -1, -2, 1, 5, -3};

       
//         int maxsum=0;

//         for(int i=0;i<arr.length-1;i++){
//             //  int sum=0;
//             int start=i;
//             for(int j=i+1;j<arr.length;j++){
//                 int end=j;

//                 for(int k=start;k<=end;k++){
//                     System.out.println(arr[k]);
//                 }
//                 System.out.println();

//                 // sum+=arr[j];
//                 //  maxsum=Math.max(sum,maxsum);

//             }
//             System.out.println();

           
//         }


//         System.out.println(maxsum);
//     }
// }

// kadanes algorithm


// public class Subarray{
//     public static void main(String args[]){
//         int arr[]={-2, -3, 4, -1, -2, 1, 5, -3};

//         int sum=0;
//         int maxsum=Integer.MIN_VALUE;

//         for(int i=0;i<arr.length;i++){
//             sum+=arr[i];

//             maxsum=Math.max(sum,maxsum);

//             if(sum<0){
//                 sum=0;
//             }
//         }
//         System.out.println(maxsum);
//     }
// }

// public class Subarray{
//     public static void main(String args[]){
//         int arr[]={1, 2, 3, 4, 5, 7, 9} ;
//         int res=0;

//         for(int i=0;i<arr.length;i++){
//             int count=0;

//             for(int j=i+1;j<arr.length;j++){
//                 if((arr[j]%2==0 && arr[j-1]%2!=0)|| arr[j]%2!=0 && arr[j-1]%2==0){

//                     count++;

//                 }else{
//                     break;
//                 }
//             }

//             res=Math.max(res,count);


//         }

//         System.out.println(res);
//     }
// }


// public class movezero{
//     public static void main(String args[]){

//         int arr[]={0,10,2,4,5};
//         int j=0;

//         for(int i=1;i<arr.length;i++){
//             if(arr[i]!=0){
              
//                 arr[j]=arr[i];
//                   j++;
//             }
//         }

//         while(j<arr.length){
           
//             arr[j]=0;
//              j++;
            
//         }

//         for(int i=0;i<arr.length;i++){

//              System.out.println(arr[i]);

//         }

       
//     }
// }



// public class longestsubarr{
//     public static void main(String args[]){
//         int arr[]={10,5,2,7,1,-10};

//         int maxlength=0;


//         for(int i=0;i<arr.length;i++){

//             int sum=0;
//             for(int j=i;j<arr.length;j++){

//                 sum+=arr[j];

//                 if(sum==15){
//                     System.out.println("start from"+i+"to"+j);
//                     int length=j-i;

//                     maxlength=Math.max(length,maxlength);


//                 }
                  

//             }

           

          
//         }
//           System.out.print(maxlength);


       
//     }
// }


// public class prefixsum{
//     public static void main(String args[]){
//         int arr[]={3,4,8,-9,9,7};

//         int rightsum=0;

//         for(int i=0;i<arr.length;i++){
//             rightsum+=arr[i];
//         }

//         int leftsum=0;

//         for(int j=0;j<arr.length;j++){

//             rightsum-=arr[j];

//             if(rightsum==leftsum){
//                 System.out.println("leftsum"+leftsum);
//                 System.out.println("equalibrium point at"+j);
//                 System.out.println("rightsum"+rightsum);
//             }

//             leftsum+=arr[j];

//         }


//     }
// }


// public class Subarray{
//     public static void main(String args[]){
//         int arr[]= {1,2,3,4};


//         int prefixproduct=1;
         
//         for(int i=0;i<arr.length;i++){
//             prefixproduct=prefixproduct*arr[i];
            
//         }

//          System.out.println(prefixproduct);



      


      
        
//     }
   
// }

// public class Subarray{
//     public static void main(String args[]){
//         int arr[]={-1,2,3,3,4,5,1};
//         int k=4;

//         int max=Integer.MIN_VALUE;

//         int sum=0;


//         for(int i=0;i<=k-1;i++){

//             sum+=arr[i];

//         }
//         max=Math.max(max,sum);


//         int start=0;
//         int end=k;

//         while(end<arr.length-1){
//             sum-=arr[start];
            
//             sum+=arr[end];

//             start++;
//             end++;

//             max=Math.max(max,sum);
//         }


//         System.out.print(max);
//     }
// }

public class Subarray{

    public static void main(String args[]){

        int arr[]={10, -10, 20, -20, 10};

        int k=0;


        int i=0;
        int j=0;
        int sum=0;
        int maxlen=0;

        while(j<arr.length){
            sum=sum+arr[j];

            if(sum>k){
                sum=sum-arr[i];
                i++;
            }

            if(sum<=k){
                maxlen=Math.max(maxlen,j-i+1);
            }

            j++;
        }

        System.out.print(maxlen);

    }


}