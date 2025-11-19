package dsa;
class Node{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data=data;
        this.next=null;
        this.prev=null; 
    }
}

public class Dblist {
    Node head=null;
    int size=0;
 void Addfirst(int data)
 {
         if(head==null)
         {
             head=new Node(data);
                size++;
                return;
         }
             Node newnode=new Node(data);
                newnode.next=head;
                head.prev=newnode;
                head=newnode;
                size++;
 }
    void addlast(int data)
    {
        Node newnode=new Node(data);
        if(head==null)
        {
            head=newnode;
        }
        else
        {
            Node tmp=head;
            while(tmp.next!=null)
            {
                tmp=tmp.next;
            }
            tmp.next=newnode;
            newnode.prev=tmp;
        }
        size++;
    }
    void mid(int data,int pos)
    {
        Node newnode=new Node(data);
        Node tmp=head;
        if(pos<0 || pos>size)
        {
            System.out.println("invalid position");
            return;
        }
        if(pos==0)
        {
            newnode.next=head;
            head.prev=newnode;
            head=newnode;
        }
        else
        {
            for(int i=0;i<pos-1;i++)
            {
                tmp=tmp.next;
            }
            newnode.next=tmp.next;
            if(tmp.next!=null)
            {
                tmp.next.prev=newnode;
            }
            tmp.next=newnode;
            newnode.prev=tmp;
        }
        size++;
    }
    void display()
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data+"<->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    Boolean checkk()
    {
        if(head==null)
        {
            return false;
        }
        Node sp= head;
        Node fp= head.next.next;
        while(fp!=null && fp.next!=null)
        {
            if(sp==fp)
            {
                System.out.println("loop detected");
                loopsize(fp);
                return true;    
            }
            sp=sp.next;
            fp=fp.next.next;
        }
        System.out.println("no loop");
        return false;
        
    }
    int loopsize(Node meet)
    {
        Node temp=meet;
        int count=1;
        while(temp.next!=meet)
        {
            count++;
            temp=temp.next;
        }
        return count;
    }
    void createloop(int pos)
    {
        if(pos<0 || pos>=size)
        {
            System.out.println("invalid position");
            return;
        }
        Node tmp=head;
        Node loopnode=null;
        for(int i=0;i<size;i++)
        {
            if(i==pos)
            {
                loopnode=tmp;
            }
            if(tmp.next==null)
            {
                tmp.next=loopnode;
                return;
            }
            tmp=tmp.next;
        }
        tmp=head;
        while(tmp.next!=null)
        {
            tmp=tmp.next;
        }
        tmp.next=loopnode;
    }
    void removeLoop()
{
    Node sp = head;
    Node fp = head;
   
    while (fp != null && fp.next != null) {
        sp = sp.next;
        fp = fp.next.next;

        if (sp == fp) break; 
    }

    if (fp == null || fp.next == null) {
        System.out.println("no loop present");
        return;
    }

    sp = head;

    while (sp != fp) {
        sp = sp.next;
        fp = fp.next;
    }

    Node start = sp;

    while (fp.next != start) {
        fp = fp.next;
    }

    fp.next = null; 
}
int contains(int key)
{
    Node temp=head;
    int index=0;
    while(temp!=null)
    {
        if(temp.data==key)
        {
            return index;
        }
        temp=temp.next;
        index++;
    }
    return -1;
}
void sett(int index,int data){
    if(index<0 || index>=size)
    {
        System.out.println("invalid index");
        return;
    }
    Node temp=head;
    for(int i=0;i<index;i++)
    {
        temp=temp.next;
    }
    temp.data=data;
}
void removeAt(int index){
    if(index<0 || index>=size)
    {
        System.out.println("invalid index");
        return;
    }
    if(index==0)
    {
        head=head.next;
        if(head!=null)
        {
            head.prev=null;
        }
    }
    else
    {
        Node temp=head;
        for(int i=0;i<index-1;i++)
        {
            temp=temp.next;
        }
        temp.next=temp.next.next;
        if(temp.next!=null)
        {
            temp.next.prev=temp;
        }
    }
    size--;
}
void reverse() {
    if (head == null || head.next == null) {
        return; 
    }

    Node current = head;
    Node temp = null;

    // Step 1: Swap next and prev for all nodes
    while (current != null) {
        temp = current.prev;      // store previous pointer
        current.prev = current.next; // swap prev and next
        current.next = temp;      // complete swap
        
        current = current.prev;   // move to next node (which is original prev)
    }

    // Step 2: After loop, temp is at the previous of null.
    // temp.prev is the new head node
    if (temp != null) {
        head = temp.prev;
    }
}
void deletefirst(){
    if(head==null) return;
    head=head.next;
    if(head!=null)
    {
        head.prev=null;
    }
    size--;
}
void deletelast(){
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
    Node tmp=head;
    while(tmp.next.next!=null)
    {
        tmp=tmp.next;
    }
    tmp.next.prev=null;
    tmp.next=null;
    size--;
}
void displayReverse() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    Node temp = head;
    while (temp.next != null) {
        temp = temp.next;
    }
    while (temp != null) {
        System.out.print(temp.data + "<->");
        temp = temp.prev;
    }
    System.out.println("null");
}
void findmid()
{
    if(head==null)
    {
        System.out.println("List is empty");
        return;
    }
    Node sp=head;
    Node fp=head;
    while(fp!=null && fp.next!=null)
    {
        sp=sp.next;
        fp=fp.next.next;
    }
    System.out.println("mid element is: "+sp.data);

}
String rever(){
    if(head==null)
    {
        System.out.println("List is empty");
        return "";
    }
    Node tmp=head;
    String str="";
    while(tmp.next!=null)
    {
        tmp=tmp.next;
    }
    while (tmp!=null) {
        str+=tmp.data;
        tmp=tmp.prev;
    }
    return str;
}
boolean isPalindrome(){
    if(head==null)
    {
        System.out.println("List is empty");
        return false;
    }
    Node tmp=head;
    String str1="";
    while(tmp!=null)
    {
        str1+=tmp.data;
        tmp=tmp.next;
    }
    String str2=rever();
    return str1.equals(str2);
}
void sort()
{
    if(head==null||head.next==null)
    {
        return;
    }
    Node current=head;
    while(current!=null)
    {
        Node index=current.next;
        while(index!=null)
        {
            if(current.data>index.data)
            {
                int temp=current.data;
                current.data=index.data;
                index.data=temp;
            }
            index=index.next;
        }
        current=current.next;
    }
}
    public static void main(String[] args) {
        Dblist list=new Dblist();
        list.Addfirst(10);
        list.Addfirst(20);
        list.addlast(30);
        list.addlast(40);
        list.display();
        list.checkk();
    }
}
