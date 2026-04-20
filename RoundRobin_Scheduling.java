import java.util.Scanner;

class RoundRobin_Scheduling 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] pid = new int[n];
        int[] at = new int[n];
        int[] bt = new int[n];
        int[] rt = new int[n]; // Remaining Time
        int[] ct = new int[n];
        int[] tat = new int[n];
        int[] wt = new int[n];

        for (int i = 0; i < n; i++) 
        {
            pid[i] = i + 1;
            System.out.print("Enter Arrival and Burst Time for Process " + (i + 1) + ": ");
            at[i] = sc.nextInt();
            bt[i] = sc.nextInt();
            rt[i] = bt[i];
        }

        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();

        int currentTime = 0;
        int completedCount = 0;
        double totalTAT = 0.0, totalWT = 0.0;

        while (completedCount < n) 
        {
            int processesExecutedThisCycle = 0;

            for (int i = 0; i < n; i++) 
            {
                if (at[i] <= currentTime && rt[i] > 0) 
                {
                    processesExecutedThisCycle++;

                    if (rt[i] > tq) 
                    {
                        currentTime += tq;
                        rt[i] -= tq;
                    } 
                    else 
                    {
                        // Process finishes its remaining time
                        currentTime += rt[i];
                        rt[i] = 0;
                        ct[i] = currentTime;
                        
                        tat[i] = ct[i] - at[i];
                        wt[i] = tat[i] - bt[i];
                        
                        totalTAT += tat[i];
                        totalWT += wt[i];
                        completedCount++;
                    }
                }
            }

            // If no process was ready to execute, CPU idles
            if (processesExecutedThisCycle == 0) 
            {
                currentTime++;
            }
        }

        System.out.println("\nPID\tArrival\tBurst\tCompletion\tTurnaround\tWaiting");
        for (int i = 0; i < n; i++) {
            System.out.println("P" + pid[i] + "\t" + at[i] + "\t" + bt[i] + "\t" + ct[i] + "\t\t" + tat[i] + "\t\t" + wt[i]);
        }
        System.out.printf("\nAverage TAT: %.2f | Average WT: %.2f\n", (totalTAT/n), (totalWT/n));
        sc.close();
    }
}