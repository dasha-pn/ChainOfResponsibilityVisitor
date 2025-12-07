package lab12.Task1;

import java.util.List;

public class ATM {
    private final DispenseHandler chain;

    public ATM(List<Integer> denominationsDesc) {
        if (denominationsDesc == null || denominationsDesc.isEmpty()) {
            throw new IllegalArgumentException("At least one denomination required");
        }

        DispenseHandler head = null;
        DispenseHandler current = null;

        for (int d : denominationsDesc) {
            DispenseHandler h = new CoinHandler(d);
            if (head == null) {
                head = h;
            } else {
                current.linkWith(h);
            }
            current = h;
        }
        this.chain = head;
    }

    public ChangeRequest withdraw(int amount) {
        ChangeRequest request = new ChangeRequest(amount);
        chain.handle(request);
        return request;
    }
}
