public class Twosum{
    public static void main(String args[]){
        // int number[]={2,7,11,15};

        int number []={3,2,4};
        int target=6;

        for(int i=0;i<number.length;i++){
            for(int j=i+1;j<number.length;j++){
                if((number[i]+number[j])==target){

                    System.out.println("[ "+ i +" " + j+" ]");

                    return;
                    
                }
            }
            
        }

        System.out.println("not get the target");
    }
}