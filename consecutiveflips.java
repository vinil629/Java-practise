public class consecutiveflips{
    public static void main(String args[]){
        int arr[]={1, 1, 0, 1, 0, 1};
        int n=arr.length;

        for(int i=1;i<arr.length;i++){

            if(arr[i]!=arr[i-1]){
                if(arr[i]!=arr[0]){
                    System.out.println("start from"+i+"to");
                }else{
                    System.out.print(i-1);
                }
            }

             	if(arr[n - 1] != arr[0]){
                     System.out.println(n-1);
    }

                }
           
        
    }
}