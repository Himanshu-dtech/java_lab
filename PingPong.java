import java.util.Random;

class PingThread extends Thread {
    public void run() {
        Random rand = new Random();
        while (true) {
            int spaces = rand.nextInt(30); // random distance from left
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < spaces; i++) sb.append(" ");
            System.out.println(sb.toString() + "ping");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}

class PongThread extends Thread {
    public void run() {
        Random rand = new Random();
        while (true) {
            int spaces = rand.nextInt(30);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < spaces; i++) sb.append(" ");
            System.out.println(sb.toString() + "PONG");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}

public class PingPong {
    public static void main(String[] args) {
        new PingThread().start();
        new PongThread().start();
    }
}