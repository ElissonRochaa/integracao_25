public class MinhaThread extends Thread {

    private int id;
    private int min;
    private int max;

    public MinhaThread(int id, int min, int max){
        this.id = id;
        this.min = min;
        this.max = max;
    }

    @Override
    public void run() {
        for(int i = min; i <= max; i++){
            System.out.println("MinhaThread " + id + " executando " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
