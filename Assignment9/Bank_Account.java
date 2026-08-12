final class Account_details{
    int balance;
    String acc_holder;
    int branch_ID;
    Account_details(int bl, String holder, int ID){
        balance = bl;
        acc_holder = holder;
        branch_ID = ID;
    }
    void display(){
        System.out.println("Account Holder: " + acc_holder);
        System.out.println("Balance available in the account: " + balance);
        System.out.println("Bank branch ID: " + branch_ID);
    }
}
public class Bank_Account {
    public static void main(String[] args){
        final int acc_no = 198;
        System.err.println("Account Number: " + acc_no);
        Account_details ac1 = new Account_details(25000,"Suryansh Rathod",25070122);
        ac1.display();
    }
}
