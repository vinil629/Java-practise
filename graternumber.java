public class graternumber{
    public static void main(String arg[]){
        // int a=4,b=3,c=6;

        // if((a>=b) && (a>=c)){
        //     System.out.print("a is bigger among them");
        // }else if(( b>=c)){
        //     System.out.print("b is greater among them");
        // }else{
        //     System.out.print("c is greater than all");
        // }

        int age=5;

        String type=(((age%2)==0)?"even":"odd");

        int num=(age>=9?5:6);

        int marks=65;

        String result=marks>=33?"pass":"fail";


        System.out.println(type);

        System.out.println(num);
        System.out.println(result);

    }
}
