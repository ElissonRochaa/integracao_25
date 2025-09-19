public class Main {
    public static void main(String[] args) {

        MinhaThread t1 = new MinhaThread(0, 0, 15);
        MinhaThread t2 = new MinhaThread(1, 16, 30);

        t1.start();
        t2.start();
    }
}