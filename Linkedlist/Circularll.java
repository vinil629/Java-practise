

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Circularll {
    public static void main(String args[]) {

        int arr[] = {1, 2, 3, 4, 5};

        Node head = arr2ll(arr);
        head = circular(head);

        head = insertbegin(head);
        head=insertend(head);
        head=deletehead(head);

        printCircular(head);
    }

    static Node insertend(Node head){
        Node ele=new Node(90);

        Node temp=head;

        while(temp.next!=head){

            temp=temp.next;

        }

        temp.next=ele;
        ele.next=head;

        return head;
    }

    static Node deletened(Node head , int k){

        if(head==null){
            return head;
        }

        if(k==1){
            return head;
        }

        

    }

    static Node deletehead(Node head){
        Node curr=head;

        while(curr.next!=head){
            curr=curr.next;
        }

        curr.next=head.next;
        head=curr.next;

        return head;
    }        




        

        
    

    static Node circular(Node head) {
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head; // make it circular
        return head;
    }

    static Node insertbegin(Node head) {
        Node newnode = new Node(9);

        if (head == null) {
            newnode.next = newnode;
            return newnode;
        }

        Node curr = head;
        while (curr.next != head) {
            curr = curr.next;
        }

        curr.next = newnode;
        newnode.next = head;
        head = newnode;

        return head;
    }

    static Node arr2ll(int arr[]) {
        Node head = new Node(arr[0]);
        Node mover = head;

        for (int i = 1; i < arr.length; i++) {
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }

        return head;
    }

    static void printCircular(Node head) {
        if (head == null) return;

        Node curr = head;
        do {
            System.out.println(curr.data);
            curr = curr.next;
        } while (curr != head);
    }
}
