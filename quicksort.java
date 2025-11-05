public class quicksort{
    public static int partition(int[] arr,int low,int high){

        int pivot=arr[low];

        int i=low;
        int j=high;

        while(i<j){
            while(arr[i]<=pivot && i<=j){
                i++;
            }

            while(arr[j]>pivot && j>=i){
                j--;
            }

            if(i<j){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;

               
            }

       


            
        }
        // System.out.println(low);
        System.out.println(pivot);

        int temp=arr[low];
        arr[low]=arr[j];
        arr[j]=temp;

        return  j;
         

    }
    public static void quicksort(int[] arr,int low,int high){

        if(low<high){
            int p=partition(arr,low,high);
            quicksort(arr,low,p-1);
            quicksort(arr,p+1,high);
        }

        



     


    };


    public static void main(String args[]){
         int arr[]={4,2,1,5,3};

         
    quicksort(arr,0,arr.length-1);


    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }

    



   
    }
}
   