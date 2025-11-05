public class hollow_pattern{

    public static void displaypattern(int rows,int cols){
        //outerloop=for no of rows
        for(int i=1;i<=rows;i++){
            //inner loop=to traverse from each cell
            for(int j=1;j<=cols;j++){
                // boundary condition i<=rows , i=1 and j<=cols , j=1

                if(i==1||i==rows || j==1 || j==cols){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();

           
        }
    }


    public static void inverted_hollow(int n){

        for(int i=1;i<=n;i++){

            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

               System.out.println();
        }

     
    }

    public static void inverted_hollow_number(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }

            System.out.println();
        }

    }

    public static void floyds(int n){
        int counter=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){

                System.out.print(counter);
                counter++;
                
            }

            System.out.println();
        }
    }

    public static void zerotoone(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((j%2)==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }

            System.out.println();
        }


    }


    public static void butterfly(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            for(int j=1;j<=i;j++){
                System.out.print("*");
            }


            System.out.println();
        }

        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void rhombus(int n){
        for(int i=1;i<=n;i++){


            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            for(int j=1;j<=n;j++){
                System.out.print("*");
            }

            System.out.println();


        }

        
    }
    public static void hollow_rhombus(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }


            for(int j=1;j<=n;j++){
                if(i==1||i==n || j==1 ||j==n ){

                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }

            System.out.println();


        }




    }

    public static void Diamond(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }


            for(int j=1;j<=(2*i)-1;j++){
                System.out.print("*");
            }

            System.out.println();
        }


        for(int i=n;i>=1;i--){
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }

            for(int j=1;j<=(2*i)-1;j++){
                System.out.print("*");
            }

            System.out.println();
        }

        


    }

    public static void main(String arg[]){
        // displaypattern(6,7);
        // inverted_hollow(4);
        // // inverted_hollow_number(5);
        // // floyds(6);
        zerotoone(4);
        // butterfly(4);
        // rhombus(5);
        // hollow_rhombus(4);
        // Diamond(4);
        
    }
}