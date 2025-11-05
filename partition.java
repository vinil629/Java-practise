// naive partition t.c && s.c=O(N) 

// class partition {
//     public static void main(String[] args) {
//        int arr[]={5,13,6,9,12,8};
//        int l=0;
//        int h=arr.length-1;
//        int p=arr.length-1;
       
//        int temp[]=new int[h-l+1];
//        int index=0;
       
//        for(int i=l;i<arr.length;i++){
//            if(arr[i]<=arr[p]){
//                temp[index]=arr[i];
//                index++;
               
//            }
//        }
       
//        for(int i=l;i<arr.length;i++){
//            if(arr[i]>arr[p]){
//                temp[index]=arr[i];
//                index++;
//            }
//        }
       
//        for(int i=0;i<temp.length;i++){
//            System.out.print(temp[i]);
//        }
       
//     }
// }

class Main {
    public static void main(String[] args) {
       int arr[]={5,13,6,9,12,8};
       int l=0;
       int h=arr.length-1;
      int pivot=arr[h];
      int i=l-1;
      
      for(int j=l;j<=arr.length-1;j++){
        
          if(arr[j]<pivot){
              i++;
              int temp=arr[i];
              arr[i]=arr[j];
              arr[j]=temp;
          }
     }
        int temp=arr[i+1];
        arr[i+1]=arr[h];
        arr[h]=temp;
        
        for(int k=0;k<arr.length;k++){
            System.out.println(arr[k]);
        }
        
        
        
          
          
       
    }
}