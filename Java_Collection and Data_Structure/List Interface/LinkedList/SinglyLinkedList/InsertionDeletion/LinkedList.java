class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class LinkedList{

    Node head;
    Node tail;

//Add value at First node
    void addAtFirst(int data){
        Node newNode;
        newNode = new Node(data);
        
        if(head == null){
        head = tail = newNode;
        return;
    }

        newNode.next = head;
        head = newNode;

    }

//Add value at Second node
    void addAtLast(int data){
        Node newNode;
        newNode = new Node(data);

        if(head==null){
            head=tail=newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

//Add value at Specific node
    void addAtSpecificIndx(int index, int data){
        Node newNode = new Node(data);

        Node temp = head;
        int i=0;

        while(i<index-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

//remove value at first node
    void removeAtFirst(){
        if(head == null){
            System.out.println("Linked List is Empty");
            return;
        }
        if(head == tail){
            head = tail = null;
            return;
        }
        head = head.next;
    }

//remove value at laast node
    void removeAtLast(){
        if(head == null){
            System.out.println("Linked List is Empty");
            return;
        }
        if(head == tail){
            head = tail = null;
            return;
        }
        Node temp = head;

        while(temp.next != tail){
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;

    }

//remove value at Specific node
    void removeAtSpecificPosition(int index){

        Node temp = head;
        int i = 0;

        while(i < index - 1) {
            temp = temp.next;
            i++;
        }

        temp.next = temp.next.next;
    }

//Display Linked List
    void displayLinkedList(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args){
        LinkedList list = new LinkedList();

        list.addAtFirst(50);
        list.addAtFirst(40);
        
        list.addAtLast(4);
        list.addAtLast(3);
        list.addAtLast(2);

        list.addAtSpecificIndx(4, 55);

        list.displayLinkedList();

        list.removeAtFirst();
        System.out.print("LL after removing first node:\n");
        list.displayLinkedList();

        list.removeAtLast();
        System.out.print("LL after removing last node:\n");
        list.displayLinkedList();

        list. removeAtSpecificPosition(1);
        list.displayLinkedList();
 
    }
}