public class ArrayCC{

    public static int linear(int number[],int key){
        for(int i=0;i<number.length;i++){
            if(number[i]==key){
                return i;
            }
        }

        return -1;
    }

    public static int largest(int number[]){

        int smallest=Integer.MAX_VALUE;
        int largest=Integer.MIN_VALUE;
        System.out.print(smallest);
        System.out.println(largest);

        for(int i=0;i<number.length;i++){
            if(smallest>number[i]){
                System.out.println("number[i]"+number[i]);
                smallest=number[i];
            }

            if(largest<number[i]){
                largest=number[i];
            }
        }

        System.out.println("smallest "+smallest);

        return largest;


      

       

    }

    public static  void Average(int number[]){

        int n=number.length;

      
        int sum=0;

        for(int i=0;i<number.length;i++){

            sum+=number[i];
            
        }

         double average=sum/n;

        System.out.println("Sum"+sum);
     
        System.out.println("average"+average);

       }

       public static int[] reverse(int number[]){
        int n=number.length-1;

        for(int i=0;i<number.length/2;i++){
            int temp=number[i];
            number[i]=number[n-i];
            number[n-i]=temp;
        }

        return number;

      
       }

       public static void print(int number[]){

        // for(int i=0;i<number.length;i++){
        //     if(number[i]%2==0){
        //         System.out.println("number is even at index"+i);
        //     }else {
        //         System.out.println("number is odd at index"+i);
        //     }
        // }

         System.out.print("Elements at even positions: ");
        for (int i = 0; i < number.length; i += 2) {  // even indexes
            System.out.print(number[i] + " ");
        }

        System.out.print("\nElements at odd positions: ");
        for (int i = 1; i < number.length; i += 2) {  // odd indexes
            System.out.print(number[i] + " ");
        }


       }
    public static void main(String arg[]){
        int number[]={2,1,3,7,6,5};

        print(number);

    //   int [] reversed=reverse(number);

    //   for(int i=0;i<reversed.length;i++){

    //        System.out.print(reversed[i]+" ");

        


    //   }

   
    //   Average(number);
        // int key=5;
        // int max=number[0];

        // int num=linear(number, key);

        // int largestnum=largest(number);
        // System.out.print("largestsum is largestnum"+largestnum);

    

        // if(num != -1){
        //     System.out.print("number found at index"+num);
        // }else{
        //     System.out.print("number not found");
        // }

      
    }
}