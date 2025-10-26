public class Income extends Thread {
    private CashRegister reg;
    public Income(CashRegister reg) {
        this.reg = reg;
    }

    @Override
    public void run() {
        for ( int i = 0; i < 5000; i++ ) {
            reg.income();
        }
    }
}
