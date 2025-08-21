import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int noOfProcess, arrivalTime, burstTime, choice;
        String processID;
        Scanner scanner = new Scanner(System.in);

        ArrayList<Process> processes = new ArrayList<>();

        System.out.println("===== CPU SCHEDULING =====");
        do {
            System.out.println("1. FCFS \n2. SJF");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            if (choice != 1 && choice != 2) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 1 && choice != 2);

        do {
            System.out.print("Enter the no. of processes: ");
            noOfProcess = scanner.nextInt();
            if (noOfProcess < 3 || noOfProcess > 10) {
                System.out.println("Valid number of processes is from 3-10 only.");
            }
        } while (noOfProcess < 3 || noOfProcess > 10);
        scanner.nextLine();

        // Process ID input
        for (int j = 0; j < noOfProcess; j++) {
            while (true) {
                System.out.print("Enter process ID: ");
                processID = scanner.nextLine();

                if (isUniqueID(processes, processID)) {
                    processes.add(new Process(processID, -1, -1));
                    break;
                } else {
                    System.out.println("Process ID already exists. Please try another ID.");
                }
            }
        }

        // Arrival Time input
        for (int i = 0; i < noOfProcess; i++) {
            while (true) {
                System.out.printf("Enter arrival time for %s: ", processes.get(i).processID);
                arrivalTime = scanner.nextInt();
                if (isUniqueAT(processes, arrivalTime, processes.get(i))) {
                    processes.get(i).arrivalTime = arrivalTime;
                    break;
                } else {
                    System.out.println("Arrival Time already exists. Please try another arrival time.");
                }
            }
        }

        // Burst Time input
        for (int i = 0; i < noOfProcess; i++) {
            System.out.printf("Enter burst time for %s: ", processes.get(i).processID);
            burstTime = scanner.nextInt();
            processes.get(i).burstTime = burstTime;
        }

        ArrayList<Process> scheduled;

        if (choice == 1) {
            scheduled = fcfs(new ArrayList<>(processes));
        } else {
            scheduled = sjf(new ArrayList<>(processes));
        }

        // Print Results
        printResults(scheduled);
    }

    // Print Table + Averages + Gantt Chart
    public static void printResults(ArrayList<Process> scheduled) {
        int totalWaiting = 0, totalTurnaround = 0;

        System.out.println("\n===== Scheduling Results =====");
        System.out.printf("%-8s %-8s %-8s %-8s %-8s %-8s\n",
                "PID", "AT", "BT", "ST", "WT", "TAT");
        for (Process p : scheduled) {
            System.out.printf("%-8s %-8d %-8d %-8d %-8d %-8d\n",
                    p.processID, p.arrivalTime, p.burstTime, p.startTime, p.waitingTime, p.turnaroundTime);
            totalWaiting += p.waitingTime;
            totalTurnaround += p.turnaroundTime;
        }

        double aveWT = (double) totalWaiting / scheduled.size();
        double aveTAT = (double) totalTurnaround / scheduled.size();

        System.out.printf("\nAverage Waiting Time: %.2f\n", aveWT);
        System.out.printf("Average Turnaround Time: %.2f\n", aveTAT);

        // Print Gantt Chart
        System.out.println("\n===== Gantt Chart =====");
        StringBuilder chart = new StringBuilder();
        StringBuilder timeline = new StringBuilder();

        for (Process p : scheduled) {
            chart.append("|  ").append(p.processID).append("  ");
            timeline.append(String.format("%-5d", p.startTime));
        }
        Process last = scheduled.get(scheduled.size() - 1);
        timeline.append(String.format("%-5d", last.startTime + last.burstTime));
        chart.append("|");

        System.out.println(chart);
        System.out.println(timeline);
    }

    // FCFS Scheduling
    public static ArrayList<Process> fcfs(ArrayList<Process> processes) {
        Collections.sort(processes, Comparator.comparingInt(p -> p.arrivalTime));
        int currentTime = 0;
        for (Process p : processes) {
            p.startTime = Math.max(currentTime, p.arrivalTime);
            p.waitingTime = p.startTime - p.arrivalTime;
            p.turnaroundTime = p.waitingTime + p.burstTime;
            currentTime = p.startTime + p.burstTime;
        }
        return processes;
    }

    // SJF Scheduling
    public static ArrayList<Process> sjf(ArrayList<Process> processes) {
        ArrayList<Process> readyQueue = new ArrayList<>();
        ArrayList<Process> completed = new ArrayList<>();

        int time = 0;
        while (completed.size() < processes.size()) {
            for (Process p : processes) {
                if (p.arrivalTime <= time && !completed.contains(p) && !readyQueue.contains(p)) {
                    readyQueue.add(p);
                }
            }

            if (readyQueue.isEmpty()) {
                time++;
                continue;
            }

            Process shortest = Collections.min(readyQueue, Comparator.comparingInt(p -> p.burstTime));
            readyQueue.remove(shortest);

            shortest.startTime = Math.max(time, shortest.arrivalTime);
            shortest.waitingTime = shortest.startTime - shortest.arrivalTime;
            shortest.turnaroundTime = shortest.waitingTime + shortest.burstTime;
            time = shortest.startTime + shortest.burstTime;

            completed.add(shortest);
        }

        return completed;
    }

    public static boolean isUniqueAT(ArrayList<Process> processes, int arrivalTime, Process current) {
        for (Process p : processes) {
            if (p != current && p.arrivalTime == arrivalTime) {
                return false;
            }
        }
        return true;
    }

    public static boolean isUniqueID(ArrayList<Process> processes, String processID) {
        for (Process p : processes) {
            if (p.processID.equals(processID)) {
                return false;
            }
        }
        return true;
    }
}


