import java.util.*;
class Node {

int data;
Node next;

Node(int data)
{
    this.data=data;
    this.next=null;
}
}

public class revision{

public static void main (String args[])
{

    Scanner sc=new Scanner(System.in);

    Node head =new Node(10);
    head.next =new Node(20);
    head.next .next =new Node(30);

    Node temp=head;

    while (temp.next != null)
    {
          temp=temp.next;
    }

    temp.next=new Node(50);
    temp=head;

    while(temp != null)
{
    
       System.out.print(temp.data +"->");
       temp=temp.next;
}  


System.out.println( );
System.out.print("enetr the element you want to search ");
int target=sc.nextInt();

boolean found=false;
int pos=1;
temp=head;

while(temp != null)
{
    if(temp.data ==target)
    {
        found=true;
        break;
    }

    temp=temp.next;
    pos++ ;
}

if(found==true)
{
    System.out.println("element found on place "+pos);
}
else{
    System.out.println("not found ");
}

    }

}
