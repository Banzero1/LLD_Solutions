package MultiThreading.Qs3;

import java.util.concurrent.Semaphore;

class SleepingBarber {

    private final int CHAIRS;

    Semaphore barber,chair;
    int totalCustomers=0;
    Object lock=new Object();

    public SleepingBarber(int chairs) {
        this.CHAIRS = chairs;
        barber = new Semaphore(0); 
        chair = new Semaphore(0);
        // initialize semaphores
    }

    // barber thread
    public void barber() throws InterruptedException {

        while (true) {

            
            chair.acquire();
            synchronized(lock){

            totalCustomers--;
            }
            barber.release();
            cutHair();
        }
    }

    // customer thread
    public void customer(int customerId) throws InterruptedException {

        synchronized(lock){
            if(totalCustomers<CHAIRS)
            {
                totalCustomers++;
                chair.release();
                

            }
            else
            {
                
                leaveShop(customerId);
            }
        }
        barber.acquire();
        getbarber(customerId);
        
    }

    private void cutHair() {
        System.out.println("Barber cutting hair");
    }

    private void getbarber(int id) {
        System.out.println("Customer " + id + " getting barber");
    }

    private void leaveShop(int id) {
        System.out.println("Customer " + id + " leaving the shop");
    }
}