public class AccountTest1 {

    public static void main(String[] args) {

        // membuat object

        SavingAccount1 account1 = new SavingAccount1();
        account1.name = "amzar";
        account1.balance = 2000.0;
        account1.balance = 0.03;

        SavingsAccount2 account2 = new SavingsAccount2();
        account2.name = "juju";
        account2.balance = 300.0;
        account2.interestRate = 0.01;

    
        // menapilkan object

        account1.displayCustomer();
        account1.displayCustomer();

    }

}