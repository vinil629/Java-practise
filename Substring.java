public class Substring{
    public static void main(String args[]){

        String str="Fun";

        int n=str.length();

        int temp=0;

        int k=n*(n+1)/2;

        // System.out.println(k);

        String arr[]=new String[k];


        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                arr[temp]=str.substring(i,j+1);
                temp++;
            }
        }

        for(int r=0;r<arr.length;r++){

            System.out.println(arr[r]);
        
        }



    }
}