import java.util.*;

class Node{
    int data;
    Node next;

    Node(int data){

        this.data=data;
        this.next=null;
    }
}
public class Searchelement{

    public static void main (String args[]){

        Scanner sc= new Scanner(System.in);
        
        Node head =new Node(10);
        head.next=new Node(20);
        head.next.next =new Node(30);
        head.next.next.next=new Node(40);
        head.next.next.next.next=new Node(50);

        Node temp=head;
        int pos=1;
        boolean found=false;

        System.out.println("enetr the value which you want to search :");
        int value=sc.nextInt();

        while(temp != null){

      if (temp.data == value ){

        System.out.println("value found  at postion  "+pos);
         found =true ;
        
        break;
     }

      temp=temp.next;
       pos++;
        }
        if (found == false){

            System.out.println("value is not found ");
        }

            


    }
}