package lab12.Task1;

import java.util.List;

public class AtmDemo {
    public static void main(String[] args) {
        ATM atm = new ATM(List.of(50, 20, 10, 5, 1));
        ChangeRequest req = atm.withdraw(137);

        System.out.println("Total coins: " + req.totalNumberOfCoins());
        System.out.println("Coins: " + req.getCoins());
    }
}
