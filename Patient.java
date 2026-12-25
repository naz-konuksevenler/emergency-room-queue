
public class Patient {
    
    int id;
    int priority;
    int admissionNumber;
    boolean isWaiting;
    int heapIndex;
    
    public Patient(int id, int priority, int admissionNumber){
        this.id = id;
        this.priority = priority;
        this.admissionNumber = admissionNumber;
        
        this.isWaiting = true;
        this.heapIndex = -1;
    }
    
    public boolean hasHigherPriorityThan(Patient other){
        
        if(this.priority != other.priority){
            return this.priority > other.priority;
        }
        return this.admissionNumber < other.admissionNumber;
    }
}
