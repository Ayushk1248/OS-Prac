import java.util.concurrent.Semaphore;

class DiningPhilosophers 
{
    static Semaphore[] forks = new Semaphore[5];

    static class Philosopher extends Thread 
    {
        int id;
        public Philosopher(int id) { this.id = id; }

        public void run() 
        {
            try {
                System.out.println("Philosopher " + id + " is thinking...");
                
                // Pick up left fork
                forks[id].acquire();
                System.out.println("Philosopher " + id + " picked up left fork.");
                
                // Pick up right fork (modulo 5 ensures P4 picks up fork 0)
                forks[(id + 1) % 5].acquire(); 
                System.out.println("Philosopher " + id + " picked up right fork and is EATING.");
                
                Thread.sleep(2000); // Eating takes 2 seconds
                
                // Put down forks
                forks[id].release();
                forks[(id + 1) % 5].release();
                System.out.println("Philosopher " + id + " finished eating and put down forks.");
                
            } catch (Exception e) { }
        }
    }

    public static void main(String[] args) 
    {
        // Initialize 5 fork semaphores, each available (1)
        for (int i = 0; i < 5; i++) {
            forks[i] = new Semaphore(1);
        }

        // Start 5 philosophers
        for (int i = 0; i < 5; i++) {
            new Philosopher(i).start();
        }
    }
}

/* =========================================================================
 * EXECUTION INSTRUCTIONS: DINING PHILOSOPHERS
 * =========================================================================
 * * 1. How to Compile:
 * javac DiningPhilosophers.java
 * * 2. How to Run:
 * java DiningPhilosophers
 * * 3. Required Input:
 * NONE. This program starts 5 threads (philosophers) automatically.
 * * 4. Expected Output:
 * You will see 5 philosophers independently thinking, trying to grab 
 * forks, eating, and putting forks down. 
 * * Because this uses Multithreading, the output will look DIFFERENT 
 * every single time you run it! This is perfectly normal. It proves 
 * the Operating System is randomly switching between the threads.
 * * Sample Output:
 * Philosopher 0 is thinking...
 * Philosopher 1 is thinking...
 * Philosopher 0 picked up left fork.
 * Philosopher 0 picked up right fork and is EATING.
 * Philosopher 2 is thinking...
 * Philosopher 0 finished eating and put down forks.
 * Philosopher 1 picked up left fork.
 * ...and so on.
 * =========================================================================
 */