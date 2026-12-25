import java.util.Scanner;
public class Main {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        if (!sc.hasNextInt()) {
            return;
        }

       
        int commandCount = sc.nextInt();

        
        PatientHashTable registry = new PatientHashTable(); 
        WaitingHeap waitingRoom = new WaitingHeap();        
        TreatmentLog historyLog = new TreatmentLog();       
       
        int admissionCounter = 1;

        
        for (int i = 0; i < commandCount; i++) {
            String command = sc.next();

            if (command.equals("ADMIT")) {
                int id = sc.nextInt();
                int priority = sc.nextInt();

              
                if (registry.get(id) != null) {
                    System.out.println("DUP");
                } else {
                    
                    Patient newPatient = new Patient(id, priority, admissionCounter);
                    admissionCounter++; 

                    registry.put(newPatient);       
                    waitingRoom.insert(newPatient); 
                    System.out.println("OK");
                }

            } else if (command.equals("NEXT")) {
               
                Patient nextPatient = waitingRoom.extractMax();

                if (nextPatient == null) {
                    System.out.println("EMPTY");
                } else {
                    nextPatient.isWaiting = false;      
                    historyLog.add(nextPatient.id);    
                    System.out.println("TREATED " + nextPatient.id);
                }

            } else if (command.equals("STATUS")) {
                int id = sc.nextInt();
                Patient p = registry.get(id);

                if (p == null) {
                    System.out.println("NOTFOUND");
                } else if (p.isWaiting) {
                    System.out.println("WAITING");
                } else {
                    System.out.println("TREATED");
                }

            } else if (command.equals("RAISE")) {
                int id = sc.nextInt();
                int newPriority = sc.nextInt();
                Patient p = registry.get(id);

                
                if (p == null || !p.isWaiting) {
                    System.out.println("NOTWAITING");
                } 
                
                else if (newPriority <= p.priority) {
                    System.out.println("NOCHANGE");
                } 
                
                else {
                    waitingRoom.raisePriority(p, newPriority);
                    System.out.println("OK");
                }

            } else if (command.equals("LOG")) {
                historyLog.printLog();

            } else if (command.equals("REPORT")) {
                if (waitingRoom.isEmpty()) {
                    System.out.println("NONE");
                } else {
                    
                    Patient[] copy = waitingRoom.getCopyOfWaitingPatients();

                    
                    PatientSorter.mergeSort(copy);

                    for (int j = 0; j < copy.length; j++) {
                        System.out.print(copy[j].id + ":" + copy[j].priority);
                        if (j < copy.length - 1) {
                            System.out.print(" ");
                        }
                    }
                    System.out.println(); 
                }
            }
        }

        sc.close();
    }
}
    
    

