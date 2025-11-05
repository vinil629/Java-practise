public class OOPS{
    public static void main(String args[]){

        // Pen p1=new Pen();
        // // p1.Setname("vinil");
        // // System.out.println(p1.name);
        // p1.name="reddy";
        // System.out.println(p1.name);

        // Pen p2=new  Pen();
        // p2.name="vin";
        // System.out.println(p2.name);

        BankAcc c1=new BankAcc();

        // c1.bname="hdfc";
        // c1.setid(2);

        // System.out.println(c1.get);

        BankAcc.nomine nm=c1.new nomine();
        System.out.println(nm.nname);






    }
}

class BankAcc{
    String bname;
    private int id;

    class nomine{
        String nname="rddy";
    }

    void setid(int newid){
        id=newid;
    }

}
class Pen{
    String name;
    int tip;

    void Setname(String newname){
        name=newname;
    }

    void setTip(int newtip){
        tip=newtip;
    }
}
