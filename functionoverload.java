public class overload{
    public static float sum(float a,float b){
        return a+b;
    }

    public static int sum(int a,int b ){
        return a+b;
    }
    
    public static double sum(double a,double b){
        return a+b;
    }

    public static void main(String arg[]){
        System.out.println(sum(2,4));
        System.out.println(sum(3.4f,5.6f));
        System.out.println(sum(4.567,3.45));

    }
}