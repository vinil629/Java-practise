import java.util.*;

class hackerrank{
    public static void main(String args[]){
        int[] arr1={2,4,5};

        int[] arr2={1,3,6,4};

        ArrayList <Integer> arr=new ArrayList<>();

        for(int i=0;i<arr1.length;i++){

            int index=-1;

            for(int j=0;j<arr2.length;j++){
                if(arr2[j]>arr1[i]){

                    index=j;
                    break;

                   
                }

                // arr.add(i);
            }

            arr.add(index);


        }

        System.out.println(arr);

    


    }
}