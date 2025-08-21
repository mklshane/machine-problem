class Process {
    String processID;
    int arrivalTime;
    int burstTime;
    int startTime;
    int waitingTime;
    int turnaroundTime;

    Process(String id, int aTime, int bTime) {
        this.processID = id;
        this.arrivalTime = aTime;
        this.burstTime = bTime;
    }
}