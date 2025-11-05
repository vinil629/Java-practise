
class Node{
    int data;
    Node next;

    Node(int data1,Node next1){
        this.data=data1;
        this.next=next1;
    }

    Node(int data1){
        this.data=data1;
        this.next=null;
    }
}

class midtohead{
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};

        Node head=arr2ll(arr);
        // head=middle2head(head);
        // head=deletealter(head);
        head=removend(head,2);


         Node temp=head;

        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;

        }

    }


    static Node removend(Node head,int k){
        Node curr=head;

        int count=0;


        while(curr!=null){

               curr=curr.next;

            count++;
         

        }

        if(count==k){

            return head.next;

        }

       

       

       
Node prev=null;
        Node slow=head;
        Node fast=head;

        for(int i=0;i<k;i++){
            fast=fast.next;
           
          
        }

       

        while(fast!=null){

            prev=slow;
            slow=slow.next;
            fast=fast.next;

        }

        prev.next=slow.next;

       

        return head;

    }


    static Node arr2ll(int arr[]){
        Node head=new Node(arr[0]);

        Node mover=head;

        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }

        return head;
    }

    private static Node middle2head( Node head){

        Node dummyslow=null;
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            dummyslow=slow;
            slow=slow.next;
            fast=fast.next.next;
        }


        fast.next=head;
        head=slow;
        dummyslow.next=null;

        return head;

        
    }

    static Node deletealter(Node head){
        Node curr=head;

        while(curr.next!=null){
            curr.next=curr.next.next;
            curr=curr.next;
        }

        return head;
    }
}