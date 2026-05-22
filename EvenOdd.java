class OddThread extends Thread {
    public void run() {
        for (int i = 1; i <= 30; i += 2) {
            System.out.println("Odd Thread: " + i);
            try { Thread.sleep(100); } catch (InterruptedException e) {}
        }
    }
}

class EvenThread extends Thread {
    public void run() {
        for (int i = 2; i <= 30; i += 2) {
            System.out.println("Even Thread: " + i);
            try { Thread.sleep(100); } catch (InterruptedException e) {}
        }
    }
}

public class EvenOdd {
    public static void main(String[] args) {
        new OddThread().start();
        new EvenThread().start();
    }
}
