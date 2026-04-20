import java.util.concurrent.Semaphore;

class ProducerConsumer 
{
    // Semaphores
    static Semaphore mutex = new Semaphore(1);   // Locks the buffer during use
    static Semaphore empty = new Semaphore(5);   // Buffer has 5 empty slots initially
    static Semaphore full = new Semaphore(0);    // Buffer has 0 full slots initially
    
    static int itemCounter = 0;

    static class Producer extends Thread 
    {
        public void run() 
        {
            try {
                for (int i = 1; i <= 3; i++) // Produces 3 items
                {
                    empty.acquire(); // Decrease empty slots
                    mutex.acquire(); // Lock buffer
                    
                    itemCounter++;
                    System.out.println("Producer produced Item: " + itemCounter);
                    
                    mutex.release(); // Unlock buffer
                    full.release();  // Increase full slots
                    
                    Thread.sleep(1000); // Wait 1 second
                }
            } catch (Exception e) { }
        }
    }

    static class Consumer extends Thread 
    {
        public void run() 
        {
            try {
                for (int i = 1; i <= 3; i++) // Consumes 3 items
                {
                    full.acquire();  // Decrease full slots (waits if 0)
                    mutex.acquire(); // Lock buffer
                    
                    System.out.println("Consumer consumed Item: " + itemCounter);
                    itemCounter--;
                    
                    mutex.release(); // Unlock buffer
                    empty.release(); // Increase empty slots
                    
                    Thread.sleep(1500);
                }
            } catch (Exception e) { }
        }
    }

    public static void main(String[] args) 
    {
        System.out.println("=== Producer Consumer Simulation ===");
        new Producer().start();
        new Consumer().start();
    }
}

/* =========================================================================
 * EXECUTION INSTRUCTIONS: PRODUCER-CONSUMER
 * =========================================================================
 * * 1. How to Compile:
 * javac ProducerConsumer.java
 * * 2. How to Run:
 * java ProducerConsumer
 * * 3. Required Input:
 * NONE. This program runs automatically using threads.
 * (It is hardcoded to produce and consume 3 items so it doesn't loop forever).
 * * 4. Expected Output:
 * You will see the Producer and Consumer taking turns. The output might 
 * vary slightly in order because they are running at the same time, 
 * but the logic will always hold (it will never consume an item that 
 * hasn't been produced yet).
 * * Sample Output:
 * === Producer Consumer Simulation ===
 * Producer produced Item: 1
 * Consumer consumed Item: 1
 * Producer produced Item: 2
 * Consumer consumed Item: 2
 * Producer produced Item: 3
 * Consumer consumed Item: 3
 * =========================================================================
 */