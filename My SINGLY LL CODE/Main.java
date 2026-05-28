import java.util.*;
class Node 
{
    int data;
    Node next;
    
    Node(int data)
    {
        this.data=data;
        this.next = null;

    }
    
}
class LinkedList{
    
Node head=null;
    Node tail = null;
    public void insert(int data)
   {
    
    Node n = new Node(data);
    
    if(head ==null)
    {
        head = n;
        tail=n;
    }
    else
    {
        tail.next=n;
        tail=n;
    }
   }
   
    public void display()
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
   }

public class Main{

    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       LinkedList l = new LinkedList();
       l.insert(30);
       l.insert(30);
        l.insert(30);
       l.display();
    }

}