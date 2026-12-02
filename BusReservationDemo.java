class BusReservation {
    private boolean isSeatAvailable = true;

    public void bookSeatUnsynchronized(String customerName) {
        System.out.println(customerName + " is checking seat availability...");
        
        if (isSeatAvailable) {
            System.out.println(customerName + " sees the seat is available. Processing booking...");
            
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            isSeatAvailable = false;
            System.out.println(" SUCCESS: Seat booked for " + customerName);
        } else {
            System.out.println(" FAILED: Sorry " + customerName + ", the seat is already booked.");
        }
    }

    public synchronized void bookSeatSynchronized(String customerName) {
        System.out.println(customerName + " is checking seat availability...");
        
        if (isSeatAvailable) {
            System.out.println(customerName + " sees the seat is available. Processing booking...");
            
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            isSeatAvailable = false;
            System.out.println(" SUCCESS: Seat booked for " + customerName);
        } else {
            System.out.println(" FAILED: Sorry " + customerName + ", the seat is already booked.");
        }
    }

    public void resetSeat() {
        isSeatAvailable = true;
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        BusReservation bus = new BusReservation();

        System.out.println(" SCENARIO 1: WITHOUT SYNCHRONIZATION ");
        
        Thread c1 = new Thread(() -> bus.bookSeatUnsynchronized("Customer 1"));
        Thread c2 = new Thread(() -> bus.bookSeatUnsynchronized("Customer 2"));

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        bus.resetSeat();

        System.out.println(" SCENARIO 2: WITH SYNCHRONIZATION ");

        Thread c3 = new Thread(() -> bus.bookSeatSynchronized("Customer 3"));
        Thread c4 = new Thread(() -> bus.bookSeatSynchronized("Customer 4"));

        c3.start();
        c4.start();

        c3.join();
        c4.join();
    }
}
