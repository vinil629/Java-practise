class Node {
    int data;
    Node prev;
    Node next;

    Node(int d){
        data=d;
        prev=null;
        next=null;
    }
}


public class Doublelist{
    public static void main(String args[]){
        Node head=new Node(5);
        Node temp1=new Node(6);
        Node temp2=new Node(7);

        head.next=temp1;

         temp1.prev=head;


       temp1.next=temp2;
      
       temp2.prev=temp1;

    //    head=addhead(head);
    // head=addend(head);
    // head=reverse(head);
    // head=deletehead(head);
    head=deleteend(head);

       Node curr=head;

       


       while(curr!=null){
        System.out.println(curr.data);
        curr=curr.next;
       }
       


    }

    static Node addhead(Node head){
        Node start=new Node(4);

        start.next=head;

        if(head!=null){
            head=start;
        }

        return start;


    }

    static Node addend(Node head){
        Node tail=new Node(8);

        if(head==null){
            return tail;
        }
        Node curr=head;

        while(curr.next!=null){
            curr=curr.next;
        }

          tail.prev=curr;

        curr.next=tail;
      


        return head;
    }

    static Node reverse(Node head){
        Node curr=head;
        Node prev=null;

        while(curr!=null){

            prev=curr.prev;
            curr.prev=curr.next;
            curr.next=prev;
            curr=curr.prev;

           

        }

        return prev.prev;
    }

    static Node deletehead(Node head){

        if(head==null || head.next==null){
            return null;
        }
        Node curr=head;

        curr=curr.next;
        curr.prev=null;
        head=curr;

        return head;
    }

    static Node deleteend(Node head){
        if(head==null || head.next==null){
            return null;
        }

        Node curr=head;

        while(curr.next!=null){

            curr=curr.next;
            
        }

        curr.prev.next=null;

        return head;
    }
}