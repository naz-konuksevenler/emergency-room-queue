
public class PatientSorter {
    public static void mergeSort(Patient[] array){
        if(array == null || array.length <= 1){
            return;
        }
        sort(array,0,array.length-1);
    }
    private static void sort(Patient[] array, int left, int right){
        if(left < right){
            int mid = left + (right - left)/2;
            sort(array, left, mid);
            sort(array,mid+1,right);
            merge(array,left,mid,right);
        }
    }
    private static void merge(Patient[] array, int left, int mid, int right){
        int n1 = mid - left +1;
        int n2 = right - mid;
        
        Patient[] leftArray = new Patient[n1];
        Patient[] rightArray = new Patient[n2];
        
        for(int i = 0; i < n1; i++){
            leftArray[i] = array[left +i];
        }
        for(int j = 0; j < n2; j++){
            rightArray[j] = array[mid + 1 + j];
        }
        
        int i = 0, j = 0;
        int k = left;
        
        while(i < n1 && j < n2){
            if(leftArray[i].hasHigherPriorityThan(rightArray[j])){
                array[k] = leftArray[i];
                i++;
            }
            else{
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }
        
        while(i < n1){
            array[k] = leftArray[i];
            i++;
            k++;
        }
        
        while(j < n2){
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }
}
