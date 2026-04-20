import java.util.*;

class FCFS_Scheduling 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of processes: ");
        int n = sc.nextInt();

        int[] pid = new int[n];
        int[] at = new int[n]; // arrival time
        int[] bt = new int[n]; // burst time
        int[] ct = new int[n]; // completion time
        int[] tat = new int[n]; // turnaround time
        int[] wt = new int[n]; // waiting time

        // Input processes
        for (int i = 0; i < n; i++) 
        {
            pid[i] = i + 1;
            System.out.print("Enter Arrival Time and Burst Time for Process " + (i + 1) + ": ");
            at[i] = sc.nextInt();
            bt[i] = sc.nextInt();
        }

        // Sort processes by Arrival Time in ascending order
        for (int i = 0; i < n - 1; i++) 
        {
            for (int j = i + 1; j < n; j++) 
            {
                if (at[i] > at[j]) 
                {
                    // swap arrival times
                    int tempAT = at[i];
                    at[i] = at[j];
                    at[j] = tempAT;

                    // swap burst times
                    int tempBT = bt[i];
                    bt[i] = bt[j];
                    bt[j] = tempBT;

                    // swap PIDs
                    int tempPID = pid[i];
                    pid[i] = pid[j];
                    pid[j] = tempPID;
                }
            }
        }

        double totalTAT = 0.0;
        double totalWT = 0.0;
        int currentTime = 0;

        // Calculate Times
        for (int i = 0; i < n; i++) 
        {
            // If CPU is idle before next process arrives
            if (currentTime < at[i]) 
            {
                currentTime = at[i]; 
            }
            
            // Calculate completion, turnaround, and waiting times
            ct[i] = currentTime + bt[i];
            currentTime = ct[i]; // Move current time forward
            
            tat[i] = ct[i] - at[i];
            wt[i] = tat[i] - bt[i];
            
            totalTAT += tat[i];
            totalWT += wt[i];
        }

        // Output results
        System.out.println("\nPID\tArrival\tBurst\tCompletion\tTurnaround\tWaiting");
        
        for (int i = 0; i < n; i++) 
        {
            System.out.println("P" + pid[i] + "\t" + at[i] + "\t" + bt[i] + "\t" + ct[i] + "\t\t" + tat[i] + "\t\t" + wt[i]);
        }

        System.out.printf("\nAverage Turnaround Time: %.2f\n", totalTAT / n);
        System.out.printf("Average Waiting Time: %.2f\n", totalWT / n);

        sc.close();
    }
}