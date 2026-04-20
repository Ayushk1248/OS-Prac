import java.util.*;

class SJF_Scheduling
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of processes: ");
        int n = sc.nextInt();

        int[] pid = new int[n];
        int[] at = new int[n];  
        int[] bt = new int[n];  
        int[] ct = new int[n];  // We will use this to check if a process is done!
        int[] tat = new int[n]; 
        int[] wt = new int[n];  
        
        for (int i = 0; i < n; i++) 
        {
            pid[i] = i + 1;
            System.out.print("Enter Arrival Time and Burst Time for Process " + (i + 1) + ": ");
            at[i] = sc.nextInt();
            bt[i] = sc.nextInt();
        }

        int currentTime = 0;
        int completedCount = 0;
        double totalTAT = 0.0;
        double totalWT = 0.0;

        while (completedCount < n) 
        {
            int shortestProcessIndex = -1;
            int minBurstTime = Integer.MAX_VALUE; 

            for (int i = 0; i < n; i++) 
            {
                // THE CHANGE IS HERE: 
                // We check "ct[i] == 0" instead of "!isCompleted[i]"
                if (at[i] <= currentTime && ct[i] == 0) 
                {
                    if (bt[i] < minBurstTime) 
                    {
                        minBurstTime = bt[i];
                        shortestProcessIndex = i;
                    }
                    if (bt[i] == minBurstTime) 
                    {
                        if (at[i] < at[shortestProcessIndex]) 
                        {
                            shortestProcessIndex = i;
                        }
                    }
                }
            }

            if (shortestProcessIndex == -1) 
            {
                currentTime++;
            } 
            else 
            {
                // Calculate times (ct will now become > 0, marking it as finished!)
                ct[shortestProcessIndex] = currentTime + bt[shortestProcessIndex];
                currentTime = ct[shortestProcessIndex]; 
                
                tat[shortestProcessIndex] = ct[shortestProcessIndex] - at[shortestProcessIndex];
                wt[shortestProcessIndex] = tat[shortestProcessIndex] - bt[shortestProcessIndex];
                
                totalTAT += tat[shortestProcessIndex];
                totalWT += wt[shortestProcessIndex];
                
                completedCount++;
            }
        }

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