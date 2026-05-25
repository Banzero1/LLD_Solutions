package MultiThreading.Qs4;

import java.util.concurrent.Semaphore;

public class ReaderWriter {

    // protects readerCount variable
    private static Semaphore mutex = new Semaphore(1);

    // controls access to shared resource
    private static Semaphore writer = new Semaphore(1);

    private static int readerCount = 0;

    static class Reader implements Runnable {

        private int readerId;

        Reader(int readerId) {
            this.readerId = readerId;
        }

        @Override
        public void run() {

            try {

                // ENTRY SECTION

                mutex.acquire();

                readerCount++;

                // first reader blocks writers
                if (readerCount == 1) {
                    writer.acquire();
                }

                mutex.release();

                // CRITICAL SECTION

                System.out.println("Reader " + readerId + " is reading.");

                Thread.sleep(1000);

                // EXIT SECTION

                mutex.acquire();

                readerCount--;

                // last reader allows writers
                if (readerCount == 0) {
                    writer.release();
                }

                mutex.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    static class Writer implements Runnable {

        private int writerId;

        Writer(int writerId) {
            this.writerId = writerId;
        }

        @Override
        public void run() {

            try {

                writer.acquire();

                // WRITING SECTION

                System.out.println("Writer " + writerId + " is writing.");

                Thread.sleep(2000);

                writer.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {

        Thread r1 = new Thread(new Reader(1));
        Thread r2 = new Thread(new Reader(2));
        Thread r3 = new Thread(new Reader(3));

        Thread w1 = new Thread(new Writer(1));
        Thread w2 = new Thread(new Writer(2));

        w1.start();
        r1.start();
        r2.start();
        
        r3.start();
        w2.start();
    }
}