package DataStructure.linkedList.Doubly;

class Node {
    int data;
    Node prev;
    Node next;

    Node(int data){
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DLL {

    Node head;

    DLL(){
        head = null;
    }

    // Insert at Head
    void insertAtHead(int val){
        Node n = new Node(val);

        if(head != null){
            head.prev = n;
        }

        n.next = head;
        head = n;
    }

    // Insert at Tail
    void insertAtTail(int val){
        Node n = new Node(val);

        if(head == null){
            head = n;
            return;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = n;
        n.prev = temp;
    }

    // Delete at Head
    void deleteAtHead(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }

        head = head.next;

        if(head != null){
            head.prev = null;
        }
    }

    // Delete by Value
    void deleteByVal(int val){
        if(head == null){
            return;
        }

        Node temp = head;

        while(temp != null && temp.data != val){
            temp = temp.next;
        }

        if(temp == null){
            System.out.println("Value not found");
            return;
        }

        if(temp.prev != null){
            temp.prev.next = temp.next;
        } else {
            head = temp.next;
        }

        if(temp.next != null){
            temp.next.prev = temp.prev;
        }
    }

    // Print List
    void printDLL(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

class Driver{
    public static void main(String[] args) {

        DLL dll = new DLL();

        dll.insertAtHead(10);
        dll.insertAtHead(20);
        dll.insertAtHead(30);
        dll.insertAtTail(5);

        dll.printDLL();

        System.out.println();
        dll.deleteAtHead();
        dll.printDLL();

        System.out.println();
        dll.deleteByVal(10);
        dll.printDLL();
    }
}