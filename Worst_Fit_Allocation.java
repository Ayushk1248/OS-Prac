import java.util.Scanner;

class Worst_Fit_Allocation 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of memory blocks: ");
        int m = sc.nextInt();
        int[] blockSize = new int[m];
        for (int i = 0; i < m; i++) {
            System.out.print("Block " + (i + 1) + " size: ");
            blockSize[i] = sc.nextInt();
        }

        System.out.print("\nEnter number of processes: ");
        int n = sc.nextInt();
        int[] processSize = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Process " + (i + 1) + " size: ");
            processSize[i] = sc.nextInt();
        }

        int[] allocation = new int[n];
        for (int i = 0; i < n; i++) { allocation[i] = -1; }

        for (int i = 0; i < n; i++) 
        {
            int worstIdx = -1;
            
            // Check ALL blocks
            for (int j = 0; j < m; j++) 
            {
                if (blockSize[j] >= processSize[i]) 
                {
                    // If it's our first find, OR if it's LARGER than our current worst find
                    if (worstIdx == -1 || blockSize[j] > blockSize[worstIdx]) 
                    {
                        worstIdx = j;
                    }
                }
            }

            // If we found a suitable block, allocate it
            if (worstIdx != -1) 
            {
                allocation[i] = worstIdx;
                blockSize[worstIdx] -= processSize[i];
            }
        }

        System.out.println("\nProcess No.\tProcess Size\tBlock No.");
        for (int i = 0; i < n; i++) 
        {
            System.out.print("P" + (i + 1) + "\t\t" + processSize[i] + "\t\t");
            if (allocation[i] != -1) { System.out.println((allocation[i] + 1)); } 
            else { System.out.println("Not Allocated"); }
        }
        sc.close();
    }
}