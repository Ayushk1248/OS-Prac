import java.util.Scanner;

class First_Fit_Allocation 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        // 1. Setup Memory Blocks (The Lockers)
        System.out.print("Enter number of memory blocks: ");
        int m = sc.nextInt();
        int[] blockSize = new int[m];
        
        System.out.println("Enter the size of each block:");
        for (int i = 0; i < m; i++) 
        {
            System.out.print("Block " + (i + 1) + ": ");
            blockSize[i] = sc.nextInt();
        }

        // 2. Setup Processes (The People with Boxes)
        System.out.print("\nEnter number of processes: ");
        int n = sc.nextInt();
        int[] processSize = new int[n];
        
        System.out.println("Enter the size of each process:");
        for (int i = 0; i < n; i++) 
        {
            System.out.print("Process " + (i + 1) + ": ");
            processSize[i] = sc.nextInt();
        }

        // 3. The Allocation Tracker
        // We use this to remember which block each process was put into.
        // We fill it with -1 first, which means "Not Allocated Yet".
        int[] allocation = new int[n];
        for (int i = 0; i < n; i++) 
        {
            allocation[i] = -1;
        }

        // 4. The First Fit Logic
        for (int i = 0; i < n; i++) // For every process...
        {
            for (int j = 0; j < m; j++) // ...walk down the line of blocks
            {
                // If this block is big enough...
                if (blockSize[j] >= processSize[i]) 
                {
                    // Assign the process to this block
                    allocation[i] = j;

                    // Reduce the available space in this block!
                    blockSize[j] -= processSize[i];

                    // STOP SEARCHING! We found our First Fit, move to the next process.
                    break;
                }
            }
        }

        // 5. Display the Results
        System.out.println("\n-------------------------------------------");
        System.out.println("Process No.\tProcess Size\tBlock No.");
        System.out.println("-------------------------------------------");
        
        for (int i = 0; i < n; i++) 
        {
            System.out.print("P" + (i + 1) + "\t\t" + processSize[i] + "\t\t");
            
            // If it is no longer -1, it got a locker!
            if (allocation[i] != -1) 
            {
                // We add 1 just so it prints "Block 1" instead of "Block 0"
                System.out.println((allocation[i] + 1)); 
            } 
            else 
            {
                System.out.println("Not Allocated");
            }
        }
        System.out.println("-------------------------------------------");

        sc.close();
    }
}