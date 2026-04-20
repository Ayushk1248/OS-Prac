import java.util.Scanner;

class SRTF_Scheduling 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] pid = new int[n];
        int[] at = new int[n];
        int[] bt = new int[n];
        int[] rt = new int[n]; // Remaining Time tracker
        int[] ct = new int[n];
        int[] tat = new int[n];
        int[] wt = new int[n];

        for (int i = 0; i < n; i++) 
        {
            pid[i] = i + 1;
            System.out.print("Enter Arrival and Burst Time for Process " + (i + 1) + ": ");
            at[i] = sc.nextInt();
            bt[i] = sc.nextInt();
            rt[i] = bt[i]; // Initially, remaining time is equal to burst time
        }

        int currentTime = 0;
        int completedCount = 0;
        double totalTAT = 0.0, totalWT = 0.0;

        while (completedCount < n) 
        {
            int shortestIdx = -1;
            int minRemainingTime = Integer.MAX_VALUE;

            // Find the shortest job that has arrived AND is not finished (rt > 0)
            for (int i = 0; i < n; i++) 
            {
                if (at[i] <= currentTime && rt[i] > 0) 
                {
                    if (rt[i] < minRemainingTime) 
                    {
                        minRemainingTime = rt[i];
                        shortestIdx = i;
                    }
                    else if (rt[i] == minRemainingTime) 
                    {
                        if (at[i] < at[shortestIdx]) { shortestIdx = i; } // Tie-breaker
                    }
                }
            }

            if (shortestIdx == -1) 
            {
                currentTime++; // Idle CPU
            } 
            else 
            {
                // Execute for exactly 1 millisecond
                rt[shortestIdx]--;
                currentTime++;

                // If it finishes on this exact millisecond
                if (rt[shortestIdx] == 0) 
                {
                    ct[shortestIdx] = currentTime;
                    tat[shortestIdx] = ct[shortestIdx] - at[shortestIdx];
                    wt[shortestIdx] = tat[shortestIdx] - bt[shortestIdx];
                    
                    totalTAT += tat[shortestIdx];
                    totalWT += wt[shortestIdx];
                    completedCount++;
                }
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