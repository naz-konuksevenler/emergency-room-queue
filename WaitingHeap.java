
public class WaitingHeap {
    
    private Patient[] heap;
    private int size;
    
    public WaitingHeap(){
        this.heap = new Patient[100005];
        this.size = 0;
    }
    
    public boolean isEmpty(){
        return size == 0;
    }
    
    private void swap(int i, int j){
        Patient temp = heap[i];
        heap[i] = heap [j];
        heap[j] = temp; 
        
        heap[i].heapIndex = i;
        heap[j].heapIndex = j;
    }
    
    private void siftUp(int index){
        while( index > 0){
            int parentIndex = (index -1)/2;
            
            if(heap[index].hasHigherPriorityThan(heap[parentIndex])){
                swap(index, parentIndex);
                index = parentIndex;
            }
            else{
                break;
            }
        }
    }
    
    private void siftDown(int index){
        while(true){
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int highest = index;
            
            if(leftChild < size && heap[leftChild].hasHigherPriorityThan(heap[highest])){
                highest = leftChild;
            }
            if(rightChild < size && heap[rightChild].hasHigherPriorityThan(heap[highest])){
                highest = rightChild;
            }
            
            if(highest != index){
                swap(index,highest);
                index = highest;
            }
            else{
                break;
            }
            
            
        
        
        }
    }
    
    public void insert(Patient patient){
        heap[size] = patient;
        patient.heapIndex = size;
        size++;
        siftUp(size - 1);
    }
    
    public Patient extractMax(){
        if(isEmpty()){
            return null;
        }
        Patient mostUrgent = heap[0];
        mostUrgent.heapIndex = -1;
        
        size--;
        if(size > 0){
            heap[0] = heap[size];
            heap[0].heapIndex = 0;
            siftDown(0);
        }
        heap[size] = null;
        return mostUrgent;
    }
    
    public void raisePriority(Patient patient, int newPriority){
        patient.priority = newPriority; 
        siftUp(patient.heapIndex);
    }
    
    public Patient[] getCopyOfWaitingPatients(){
        Patient[] copy = new Patient[size];
        for(int i = 0; i < size; i++){
            copy[i] = heap[i];
        }
        return copy;
    }
}
    



