
public class PatientHashTable {
    
    private class HashNode{
        Patient patient;
        HashNode next;
        
        public HashNode(Patient patient){
            this.patient = patient;
            this.next = null; 
        }
    }
    
    private final int CAPACITY = 100003;
    private HashNode[] buckets;
    
    public PatientHashTable(){
        this.buckets = new HashNode[CAPACITY];
    }
    
    private int getBucketIndex(int id){
        return Math.abs(id) % CAPACITY;
    }
    
    public void put(Patient patient){
        int index = getBucketIndex(patient.id);
        HashNode newNode = new HashNode(patient);
        
        newNode.next = buckets[index];
        buckets[index] = newNode;
    }
    
    public Patient get(int id){
        int index = getBucketIndex(id);
        HashNode current = buckets[index];
        
        while(current != null){
            if (current.patient.id == id){
                return current.patient;
            }
            current = current.next;
        }
        return null;
    
    }
}
