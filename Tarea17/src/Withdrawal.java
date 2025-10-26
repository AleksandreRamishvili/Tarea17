public class Withdrawal extends Thread{
    private CashRegister reg;
    public Withdrawal(CashRegister reg) {
        this.reg = reg;
    }

    @Override
    public void run() {
        for ( int i = 0; i < 3000; i++ ) {
            reg.withdrawal();
        }
    }
}
