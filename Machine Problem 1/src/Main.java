import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int noOfProcess, arrivalTime, burstTime, totalWT = 0, totalTAT = 0, startTime, currentTime = 0;
        String processID;
        double aveWT = 0, aveTAT = 0;
        Scanner scanner = new Scanner(System.in);

        ArrayList<Process> processes = new ArrayList<>();
        do{
        System.out.print("Enter the no. of processes: ");
        noOfProcess = scanner.nextInt();
        if(noOfProcess < 3 || noOfProcess > 10){
            System.out.println("Valid number of processes is from 3-10 only.");
        }
    }while(noOfProcess < 3 || noOfProcess > 10);
        scanner.nextLine();


            for (int j = 0; j < noOfProcess; j++) {
                // enter process ID
                while(true){
                    System.out.print("Enter process ID: ");
                    processID = scanner.nextLine();

                    if (isUniqueID(processes, processID)){
                        processes.add(new Process(processID, 0, 0));
                        break;
                    } else {
                        System.out.println("Process ID already exists. Please try another ID.");
                    }
            }

            }

            for (int i = 0; i < noOfProcess; i++) {
                // enter arrival time
                while(true) {
                    System.out.printf("Enter arrival time for %s: ", processes.get(i).processID);
                    arrivalTime = scanner.nextInt();
                    if(isUniqueAT(processes,arrivalTime)){
                        processes.get(i).arrivalTime = arrivalTime;
                        break;
                    }else {
                        System.out.println("Arrival Time already exists. Please try another arrival time.");
                    }
                }

            }

            for (int i = 0; i < noOfProcess; i++) {
                // enter burst time
                System.out.printf("Enter burst time for %s: ", processes.get(i).processID);
                processes.get(i).burstTime = scanner.nextInt();
                scanner.nextLine();
            }







        Collections.sort(processes, Comparator.comparingInt(p -> p.arrivalTime)) ;
        System.out.println("\nProcesses Sorted by Arrival Time:");
        for (Process p : processes) {
            System.out.println(p.processID + "  Arrival: " + p.arrivalTime + "  Burst: " + p.burstTime);
        }


        for (int i = 0; i < processes.size(); i++) {
            Process p = processes.get(i);

            // calculate for the start time
            p.startTime = Math.max(currentTime, p.arrivalTime);

            // waiting time = start time - arrival time
            p.waitingTime = p.startTime - p.arrivalTime;

            // calculate for the Turnaround time
            p.turnaroundTime = p.waitingTime + p.burstTime;

            // update current time
            currentTime = p.startTime + p.burstTime;

            totalWT += p.waitingTime;
            totalTAT += p.turnaroundTime;

        }

        aveWT = (double) totalWT/noOfProcess;
        aveTAT =(double) totalTAT/noOfProcess;

        System.out.printf("\nAverage waiting: %.2f\n", aveWT );
        System.out.printf("Average turn-around time: %.2f", aveTAT);



    }

    public static boolean isUniqueAT(ArrayList<Process> processes, int arrivalTime) {
        for(Process p: processes){
            if(p.arrivalTime != 0 && p.arrivalTime == arrivalTime){
                return false;
            }
        }
        return true;
    }

    public static boolean isUniqueID(ArrayList<Process> processes, String processID) {
        for(Process p: processes){
            if(p.processID.equals(processID)){
                return false;
            }
        }
        return true;
    }
}
