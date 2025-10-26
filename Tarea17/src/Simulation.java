public class Simulation {
    public static void main( String[] args ) {
        CashRegister reg = new CashRegister();

        Thread income = new Income(reg);
        Thread withdrawal = new Withdrawal(reg);

        income.start();
        withdrawal.start();

        try{
            income.join();
            withdrawal.join();
        } catch ( InterruptedException e ) {
            e.printStackTrace();
        }

        System.out.println("Final Capital: " + reg.getCapital());

    }
}
