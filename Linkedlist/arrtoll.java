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

class arrtoll{
    public  static void main(String args[]){
        int arr[]={2,3,4,5,78};

        Node head=arr2ll(arr);

        // head=removes(head);
        // head=tailremove(head);
        // head=deletekth(head,4);

        // head=addhead(head);
        // head=addatlast(head,5);

        head=inseratbefore(head,15,5);
        // head=addatk(head,8,34);

        Node temp=head;

        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;

        }

        System.out.println("lengthoflinkedlist" + lengthOfLinkedList(head));
    }

    private static Node inseratbefore(Node head,int ele,int base){

        if(head==null){
            return head;
        }

        if(head.data==base){
            Node newnode=new Node(ele);

            newnode.next=head;
            return newnode;
        }
            Node temp=head;

            while(temp.next!=null && temp.next.data!=base){
                temp=temp.next;
            }


            if (temp.next == null) {
        System.out.println("❌ Error: Base element " + base + " not found. Insertion failed!");
        return head;
    }

            Node newnode=new Node(ele);

            newnode.next=temp.next;
            temp.next=newnode;

            return head;
    }

     private static Node addatk(Node head,int k,int value){
        
        Node kth=new Node(value);
        
if(k==1 || head==null){
    kth.next=head;
    return kth;
}

Node temp=head;
int count=1;
        while(temp!=null && count<k-1){

            temp=temp.next;

            count++;



        }

        if(temp==null){
            System.out.println("position out of range ,insering at the end");
            return head;
        }
        kth.next=temp.next;

        temp.next=kth;

        return head;
        
       
    }

    private static Node addhead(Node head){
        Node temp=new Node(10);
        temp.next=head;
        head=temp;

        return head;
    }

    private static Node addatlast(Node head,int j){
        Node temp=head;

        Node newone=new Node(j);


        while(temp.next!=null){

            temp=temp.next;
            
        }

        temp.next=newone;

        return head;


    }

    

   

    private static Node deletekth(Node head,int k){

         if(head==null){
            return head;
        }

        if(k==1){
            return head.next;
        }
        Node temp=head;
        // Node prev=head;
        int count=1;

        

       

        while(temp !=null && count < k-1){

            temp=temp.next;

             count++;


            //  if(count==k){
            //     prev.next=temp.next;
            //     temp=temp.next;

                
            // }
            // prev=temp;
            // temp=temp.next;
           
           

        }

        if(temp==null || temp.next==null){
            return head;
        }

        temp.next=temp.next.next;

        return head;
    }


    static Node arr2ll(int[] arr){
        Node head=new Node(arr[0]);

        Node mover=head;

        for(int i=1;i<arr.length;i++){

            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }

        return head;
    }

    static int lengthOfLinkedList(Node head) {
        int cnt = 0;
        Node temp = head;
        while (temp != null) {
            cnt++;
            temp = temp.next;
        }
        return cnt;
    }

    private static  Node removes(Node head){
        if(head==null){
            return null;
        }

       head=head.next;
       return head;

    }

    private static Node tailremove(Node head){
        Node temp=head;

        while(temp.next.next!=null){

            temp=temp.next;
           

           
        }
        temp.next=null;

        return head;
    }

    
}