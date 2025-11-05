class recursion{
    public static void main(String args[]){

        // int [] arr={1,2,3,4,5};
        // reverse(arr,start,end);

    //   for (int num : str) {
    //         System.out.print(num + " ");
    //     }


        String str="MADAM";

         int start=0;
    int end=str.length()-1;

    System.out.println(palindrome(str,start,end));

    

    
    }

    public static boolean palindrome(String s,int i,int j){

        if(i>=j){
            return true;
        }

        if(s.charAt(i)!=s.charAt(j)){
        return false;
        }

       return  palindrome(s,i+1,j-1);
    }

    // public static void reverse(int[] arr,int start,int low){
    //     if(start>=low){
    //         return ;
    //     }

    //     int temp=arr[start];
    //     arr[start]=arr[low];
    //     arr[low]=temp;

    //     reverse(arr,start+1,low-1);

        
    // }

   
}

//  public static int factorial(int n){
//         if(n==0){
//             return 1;
//         }

//         return n*factorial(n-1);
//     }
    // public static int sum(int n){
    //     if(n==0){
    //         return 0;
    //     }

    //     return n+sum(n-1);
    // }

//    public static void printnum(int i) {
//     if (i == 0) {
//         return;
//     }

//     printnum(i - 1);
//     System.out.println(i);
// }


    // public static int print(int i, int n){

    //     if(i>n){
    //         return 0;
    //     }

    //      print(i+1,n);


    //     System.out.println(i);

        

    // }
