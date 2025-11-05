public class Dividestring{
    public static void main(String args[]){
        String str="aaaabbbbcccc";

        int len=str.length();

        int n=3;

        int chars=len/n;

        int temp=0;

        String[] eqlstr= new String[n];

        if(len%n!=0){

            System.out.println("string not didide into n equal parts");

        }else{

        

        for(int i=0;i<len;i=i+chars){

            String part=str.substring(i,i+chars);
            eqlstr[temp]=part;
            temp++;

        }

        for(int i=0;i<eqlstr.length;i++){
            System.out.println(eqlstr[i]);
        }

        }
    }
}