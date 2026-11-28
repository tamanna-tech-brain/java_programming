package LinkedList;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class LinkedList{  //user defined data structure
    Node head;  //Null
    Node tail;  //Null
    int size;
    int search(int val){
        if(head == null) return -1;
        Node temp = head;
        int idx = 0;
        while(temp != null){
            if(temp.val == val) return idx;
            temp = temp.next;
            idx++;
        }
        return -1;
    }
    void addAtHead(int val) {
        Node temp = new Node(val);
        if(head==null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void addAtTail(int val){
        Node temp = new Node(val);
        if(tail==null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void insetAtIdx(int val, int idx){
        if(idx == 0) {
            addAtHead(val); return;
        }
        if(idx==size) {
            addAtTail(val); return;
        }
        Node temp = head;
        for(int i =0; i<idx-1; i++){
            temp = temp.next;
        }
        Node t = new Node(val);
        t.next = temp.next;
        temp.next= t;
        size++;
    }
    void deleteAtIdx( int idx){
        if(idx<0 || idx>size){
            System.out.println("Invalid"); return ;
        }
        if(idx == 0){
            deleteAtHead(); return;
        }
        Node temp = head;
        for(int i =1; i<=idx-1; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;    //delete
        if(idx == size-1) tail = temp;
        size--;
    }
    int get(int idx){
        Node temp = head;
        for(int i =1; i<=idx; i++){
            temp = temp.next;
        }
        return temp.val;
    }
    void deleteAtHead() {
        if(head == null) { System.out.println("listv is empty");
        return;
    }
        head= head.next;
        if(head==null) tail =null;
        size--;
    }
    void deleteAtTail(){
        if(tail == null) {
            System.out.println("empty"); return;
        }
        if(head == tail) { head = tail = null;
        } else { Node temp = head;
        while(temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }
        size--;
    }
    void display(){
        if(head == null) return;
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public interface LinkedListDataStructure {
    public static void main(String[] args){
        LinkedList l1 = new LinkedList();
        l1.addAtTail(10); l1.display();
        System.out.println(l1.size);
        l1.addAtTail(20); l1.display();
        System.out.println(l1.size);
        l1.addAtTail(30); l1.display();
        System.out.println(l1.size);
        l1.addAtTail(40); l1.display();
        System.out.println(l1.size);
        l1.addAtHead(50); l1.display();
        System.out.println(l1.size);
        l1.addAtHead(60);l1.display();
        System.out.println(l1.size);
        l1.deleteAtHead();l1.display();
        System.out.println(l1.size);
        l1.deleteAtTail(); l1.display();
        System.out.println(l1.size);
        l1.insetAtIdx(40,2); l1.display();
        System.out.println(l1.size);
        System.out.println(l1.get(4));
        System.out.println(l1.size);
        l1.deleteAtIdx(2); l1.display();
        System.out.println(l1.size);
    }
}
