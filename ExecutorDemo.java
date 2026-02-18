import java.util.concurrent.*;

class Task implements Runnable {
    int id;

    Task(int id) {
        this.id = id;
    }

    public void run() {
        System.out.println("Thread " + id + " running by " +
                Thread.currentThread().getName());
    }
}

public class ExecutorDemo {

    public static void main(String[] args) {

        // Single Thread Executor
        ExecutorService single =
                Executors.newSingleThreadExecutor();

        // Cached Thread Pool
        ExecutorService cached =
                Executors.newCachedThreadPool();

        // Fork Join Pool
        ForkJoinPool forkJoin =
                new ForkJoinPool();

        System.out.println("Single Thread:");

        for(int i=1;i<=3;i++){
            single.execute(new Task(i));
        }

        System.out.println("\nCached Thread Pool:");

        for(int i=4;i<=7;i++){
            cached.execute(new Task(i));
        }

        System.out.println("\nFork Join:");

        for(int i=8;i<=12;i++){
            forkJoin.execute(new Task(i));
        }

        single.shutdown();
        cached.shutdown();
        forkJoin.shutdown();
    }
}
