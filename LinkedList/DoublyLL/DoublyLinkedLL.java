package LinkedList.DoublyLL;

import java.util.Scanner;

class Node{
    int val;
    Node next;
    Node prev;
    Node(int val ){
        this.val = val;
    }
}
class DLL{
    Node head;
    Node tail;
    int size;
    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void displayReverse(){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head == null) head = tail = temp;
        else{
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;
    }
    void insertAtTail(int val){
        Node temp = new Node(val);
        if(head == null) head = tail = temp;
        else{
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }
    void deleteAtHead(){
        if(head == null) return;
        if(head == tail){
            head = tail = null;
        }
        else{
            head = head.next;
            head.prev = null;
        }
        size--;
    }
    void deleteAtTail(){
        if(head == null) return;
        if(head == tail){
            head = tail = null;
        }
        else{
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }
    void insertAtIdx(int val, int idx){
        if(idx < 0 || idx>size){
            System.out.println("invalid");
            return;
        }
        if(idx == 0){
            insertAtHead(val);
            return;
        }
        if(idx == size){
            insertAtTail(val);
            return;
        }
        Node a = new Node(val);
        Node temp = head;
        for(int i =0; i<idx-1; i++){
            temp = temp.next;
        }
        a.prev = temp;
        a.next = temp.next;
        temp.next = a;
        a.next.prev = a;
        size++;
}
}
public class DoublyLinkedLL {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    DLL list = new DLL();

    list.insertAtHead(sc.nextInt());
    list.insertAtHead(sc.nextInt());
    list.insertAtHead(sc.nextInt());
    list.insertAtHead(sc.nextInt());

    System.out.println("After insertion at head:");
    list.display();
    list.displayReverse();

    list.insertAtTail(sc.nextInt());
    list.insertAtTail(sc.nextInt());
    list.insertAtTail(sc.nextInt());
    list.insertAtTail(sc.nextInt());

    System.out.println("After insertion at tail:");
    list.display();
    list.displayReverse();

    list.deleteAtHead();

    System.out.println("After deletion at head:");
    list.display();

    list.deleteAtTail();

    System.out.println("After deletion at tail:");
    list.display();

    int val = sc.nextInt();
    int idx = sc.nextInt();
    list.insertAtIdx(val, idx);
    System.out.println("After insertion at index:");
    list.display();
    }
}
