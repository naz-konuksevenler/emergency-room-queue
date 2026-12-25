
public class TreatmentLog {
    
    private class Node{
        
        int patientId;
        Node next;
        
        public Node(int patientId){
            this.patientId = patientId;
            this.next = null;
        }
    }
    
    private Node head;
    private Node tail;
    
    public TreatmentLog(){
        this.head = null;
        this.tail = null;
    }
    
    public void add(int patientId){
        
        Node newNode = new Node(patientId);
        
        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            tail = newNode;
        }
    }
    
    public void printLog(){
        
        if (head == null){
            System.out.println("NONE");
            return;
        }
        
        Node current = head;
        
        while(current != null){
            System.out.print(current.patientId);
            
            if(current.next != null){
                System.out.print(" ");
            }
            current = current.next;
        }
        System.out.println();
    } 
    
}
