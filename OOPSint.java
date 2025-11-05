class OOPSint{
    public static void main(String args[]){
        Chaishop bd1=new Chaishop();

        System.out.println(bd1.Oname);
        System.out.println(bd1.Sname);
        bd1.display();
        bd1.show();

    }
}

interface Owner{
    String Oname="vinil";
    int Ono=9;

    void display();



}

interface Chaipodisupplier{
    String Sname="reddy";
    int Sno=6;

    void show();

}

class Chaishop implements Owner , Chaipodisupplier{

     public void display(){
        System.out.println("its from owner");
    }

    public void show(){
        System.out.println("its from chaisupplier");
    }

   

}