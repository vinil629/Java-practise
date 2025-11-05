import java.util.*;

public class Strings{
    public static void main(String args[]){


        //  String fruits[] = {"apple", "mango", "banana"};

        // String largest=fruits[0];

        // for(int i=0;i<fruits.length;i++){
        //     if(largest.compareTo(fruits[i])<0){
        //         largest=fruits[i];
        //     }
        // }

        // System.out.println(largest);

        // char arr[]={'a','b','c','d','e'};

        // String a="hello";

        // System.out.print(a);
        // System.out.println(arr.length);

        // Scanner sc=new Scanner(System.in);
        // String name;
        // name=sc.nextLine();
        // System.out.println(name);

        // System.out.println(name.length());


        // String fname="vinil";
        // String sname="reddy";

        // String fullname= fname+" "+sname;
        // char c='v';
        // int g=99;


        // System.out.println(fullname+" "+c+g);
        // System.out.println(99+fullname);

        // System.out.println(fullname.charAt(3));

        // String s="madam";

        // int i=0;
        // int j=s.length()-1;

        // // System.out.print(j);

        // boolean isPalindrome=true;

        // while(i<=j){
        //    if(s.charAt(i)!=s.charAt(j)){
        //     isPalindrome=false;
        //     break;
        //    }

        //     i++;
        //     j--;

        // }

        // if(!isPalindrome){
        //     System.out.println("given string is not palindrome");
        // }else{
        //     System.out.print("its a palindrome");
        // }

        // String str="abbc";
        // String str1="def";
        // String str3="ghi";

        // System.out.print(str.replace("b","").length());

        // System.out.print(str==str1 + " " + str==str2);

//         String str = new String("Welcome to TpointTech");   
// String str1 = new String("Welcome to TpointTech");  
// // String s5=new String(str1.intern());
// System.out.println(str.intern() == str1.intern());

// // System.out.println(str1==s5);

// String str3="vin";

// String s4=str3.intern();


// System.out.println(str==str3);
// System.out.println(str3==s4);
// System.out.println(str.equals(str1)); // prints false  
// System.out.println(str1==str);

StringBuffer sb=new StringBuffer();    
System.out.println(sb.capacity());//default 16    
sb.append("Hello");    
System.out.println(sb.capacity());//now 16    
sb.append("java is my favourite language");    
System.out.println(sb.capacity());//now (16*2)+2=34 i.e (oldcapacity*2)+2    
sb.ensureCapacity(34);//now no change    
System.out.println(sb.capacity());//now 34    
sb.ensureCapacity(50);//now (34*2)+2    
System.out.println(sb.capacity());//now 70    

       



    



    }
}