public class btod{

    public static int conversion(int binnum){
        
       int pow=0;
       int decnum=0;

       while(binnum>0){

       int lastdigit=binnum%10;
       decnum=decnum+(lastdigit*(int)Math.pow(2,pow));
       binnum=binnum/10;
       pow++;
       }

       System.out.println("power is"+pow);
       System.out.println("decnum"+decnum);


       return decnum;


    }
    public static void main(String arg[]){

        conversion(100);

        

    }
}