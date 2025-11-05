public class Removeduplicates{

    public static void main(String args[]){
        int nums[]={1,1,2};
         int j=0;

        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]){

                j++;
                
               
                nums[j]=nums[i];
                 
            }
        }

        // System.out.print(j);

        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);

        }
        
    }

}