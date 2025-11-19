package dsa;
class node
{
    int data;
    node next;
    node(int data)
    {
        this.data=data;
        this.next=null;
    }
}
class Func
{
    int size=0; 
    node head = null;
    void Addfirst(int data)
    {
        size++;
        node newnode = new node(data);
        if(head==null)
        {
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }
    void addlast(int data)
    {
        size++;
        node newnode =new node(data);
         if(head==null)
        {
            head=newnode;
            return;
        }
        node tmp=head;
        while(tmp.next!=null)
        {
            tmp=tmp.next;
        }
        tmp.next=newnode;
    }
    void display()
    {
        node temp=head;
        while (temp!=null) 
        {
         System.out.print(temp.data+"->");
         temp=temp.next;   
        }
        System.out.println("null");
    }
    void mid(int data,int pos)
    {
        size++;
        node newnode=new node(data);
        node tmp=head;
        if(pos==0)
        {
            newnode.next=head;
            head=newnode;
            return;
        }
        for(int i=0;i<pos-1&&tmp!=null;i++)
        {
           tmp=tmp.next;
        }
        if(tmp==null)
        {
            System.out.println("Position out of bounds");
            return;
        }
        newnode.next=tmp.next;
         tmp.next=newnode;
    }
    void deletefirst(int p) {
    if (head == null) return;
    node temp = head;
    int i = 0;
    while (i < p && temp != null) {
        temp = temp.next;
        i++;
    }
    head = head.next;
    size--;
}

    void deletelast(int p)
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        if(head.next==null)
        {
            head=null;
            size--;
            return;
        }
        node tmp=head;
        while(tmp.next.next!=null)
        {
            tmp=tmp.next;
        }
        
        int i=0;
        node temp=head;
        while (i<p&&temp!=null) 
        {
         temp=temp.next;  
         i++;
            
        }
        tmp.next=null;
        size--;

    }
    int size()
    {
        return size;
    }
    void clear()
    {
        head=null;
        size=0;
    }
    boolean contains(int data)
    {
        node temp=head;
        while (temp!=null) 
        {
         if(temp.data==data)
         {
            return true; 
         }
         temp=temp.next;   
        }
        return false;
    }
    Func extnt(Func lst)
{
    Func newlist = new Func();

    // Copy current list (this)
    node temp = this.head;
    while (temp != null)
    {
        newlist.addlast(temp.data);
        temp = temp.next;
    }

    // Copy given list (lst)
    temp = lst.head;
    while (temp != null)
    {
        newlist.addlast(temp.data);
        temp = temp.next;
    }

    return newlist;
}

    int indexof(int data)
    {
        node temp=head;
        int index=0;
        while (temp!=null) 
        {
         if(temp.data==data)
         {
            return index; 
         }
         temp=temp.next;   
         index++;
        }
        return -1;
    }
    
}
public class List
{
    public static void main(String[] args) {
        Func lt =new Func();
        lt.Addfirst(20);
        //adds 20
        lt.addlast(5);
        //20_>5
        lt.addlast(15);
        //20->5->15
        lt.display();
        //20->5->15->null
        lt.Addfirst(66);
        //66->20->5->15
        lt.mid(25, 0);
        //25->66->20->5->15
        lt.addlast(89);
        lt.display();
        //25->66->20->5->15->89->null
        lt.deletefirst(1);
        //25->20->5->15->89
        lt.display();
        //25->20->5->15->89->null
        lt.deletelast(3);
        //25->20->5->15
        lt.display();
        //25->20->5->15->null
        System.out.println("Size of linked list is: "+lt.size());
        lt.contains(20);
        System.out.println("Is 20 present in the list? "+lt.contains(20));
        Func newlist=lt.extnt(lt);
        System.out.print("New list created by extnt function: ");
        newlist.display();
        System.out.println("Index of 15 is: "+lt.indexof(15));
    }
}