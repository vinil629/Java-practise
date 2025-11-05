public class inserionsort{
    public static void main(String args[]){
        int arr[]={20,5,40,60,10,30};

        for(int i=1;i<arr.length;i++){
            for(int j=0;j<=i-1;j++){

                if(arr[i]<arr[j]){

                      int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;

                }
              
            }
        }

        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}