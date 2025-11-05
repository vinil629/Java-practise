// public class ScopeQuiz {
//     public static void display() {
//         int x = 5;
//         if (x > 0) {
//             int y = 10;
//             System.out.println("x = " + x);
//             System.out.println("y = " + y);
//         }
//         System.out.println("x again = " + x);
//         System.out.println("y again = " + y); // 👈 What happens here?
//     }

//     public static void main(String[] args) {
//         display();
//     }
// }



public class sum{

    public static void add(){
        boolean opp=true;

        if(true){
            int a=1;
            int b=4;

            int sum=a+b;

            System.out.println(sum);
        }

        // System.out.println(sum); cant find the symbol

    }
    public static void main(String arg[]){
        add();
    }
}