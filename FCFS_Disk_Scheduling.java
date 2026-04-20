import java.util.*; // To use Math.abs() for absolute values

class FCFS_Disk_Scheduling 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial position of the read/write head: ");
        int initialHead = sc.nextInt();

        System.out.print("Enter the number of disk requests: ");
        int n = sc.nextInt();

        int[] requests = new int[n];
        
        System.out.println("Enter the track requests one by one:");
        for (int i = 0; i < n; i++) 
        {
            requests[i] = sc.nextInt();
        }

        int totalHeadMovement = 0;
        int currentHead = initialHead;

        System.out.println("\nPath of the Read/Write Head:");
        System.out.print(initialHead);

        // Calculate the movement for each request
        for (int i = 0; i < n; i++) 
        {
            // The distance is the absolute difference between the current position and the next request
            int distance = Math.abs(requests[i] - currentHead);
            totalHeadMovement += distance;
            
            // Move the head to the new position
            currentHead = requests[i];
            
            System.out.print(" -> " + currentHead);
        }

        System.out.println("\n\nTotal Head Movement: " + totalHeadMovement + " cylinders");

        sc.close();
    }
}