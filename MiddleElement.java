
class Node{

    int data;
    Node next;

    Node(int data ){
    this.data=data;
    this.next=null;

    }
}

public class MiddleElement{

    public static void main (String args[]){

      Node head=new Node(10);
      head.next=new Node(20);
      head.next.next=new Node(60);
      head.next.next.next=new Node(40);
      head.next.next.next.next=new Node(50);

        Node fast=head;
        Node slow=head;
         
         
        while(fast != null && fast.next != null){

            slow=slow.next;
            fast=fast.next.next;

        }

        System.out.println(slow.data);


    }
}