public class CashRegister {
    private double capital = 1000.0;

    public synchronized void income(){
        capital += 10;
    }

    public synchronized void withdrawal(){
        capital -= 10;
    }

    public double getCapital() {
        return capital;
    }
}
