class OOPSE{
    public static void main(String args[]){

        Chaishop bd1=new Chaishop("adda",4,"hyd",7,0);
        bd1.Annachai(50);
       System.out.println(bd1.ownername);
        bd1.display();

        Xeroxshop xbd1=new Xeroxshop("xyz",2,4);
        System.out.println(xbd1.ownername);
        xbd1.display();

        // Room room=new Room(12,5);


        

    }
}
class Owner{
    String ownername="vinil";
    int phn=89;
}

class Xeroxshop extends Owner{//inheritance
    String branchname;
    int perpaper;
    int papersold;

    public Xeroxshop(String branchname,int perpaper,int papersold){
        this.branchname=branchname;
        this.perpaper=perpaper;
        this.papersold=papersold;

    }

    public void display()
    {
         System.out.println(branchname +"  " + perpaper + " " + papersold);
         revenue();



    }

    public void revenue(){
        System.out.println(perpaper*papersold);
    }



}


class Chaishop extends Owner{//inheritance
    String branchname;
    int workers;
    String address;
    int pricepercup;
    int cupsold;

    public Chaishop(String branchname,int workers,String address,int pricepercup, int cupsold){
       this.branchname=branchname;
       this.workers=workers;
       this.address=address;
       this.pricepercup=pricepercup;
       this.cupsold=cupsold;
      
    }

    public void Annachai(int members){
        cupsold+=members;
    }



    public void display(){
        System.out.println(branchname +" its had workers " + workers + ",location at " + address);
         revenue();
    }

    public void revenue(){
        System.out.println(branchname + " branch revenue is " + (pricepercup*cupsold));
    }



   
}

// class Chaipodi


 
// class Room extends Chaishop{
//     int roomno;
//     int nofchairs;

//     public Room(int roomno,int nofchairs){
//         this.roomno=roomno;
//         this.nofchairs=nofchairs;

//     }
    




// }
 // void setbranchname(String bn){
    //     branchname=bn;
       
    // }

    // void setworkers(int wk){
    //     workers=wk;
    // }


    //
    // Chaishop bd2=new Chaishop();
        // bd1.setbranchname("btechadda");
        // bd1.setworkers(3);

        // bd2.setbranchname("engineere masthi");
        // bd2.setworkers(5);

        // System.out.println(bd1.branchname);
        // System.out.println(bd1.workers);
        // System.out.println(bd1.address);
        // System.out.println(bd2.branchname);
        // System.out.println(bd2.workers);