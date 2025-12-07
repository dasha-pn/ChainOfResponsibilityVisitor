package lab12.Task1;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import lombok.Getter;

public class ChangeRequest {
    @Getter
    private int amount;
    private final Map<Integer, Integer> coins = new LinkedHashMap<>();

    public ChangeRequest(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be non-negative");
        }
        this.amount = amount;
    }

    public void subtract(int value) {
        amount -= value;
    }

    public void addCoins(int denomination, int count) {
        if (count <= 0) return;
        coins.merge(denomination, count, Integer::sum);
    }

    public Map<Integer, Integer> getCoins() {
        return Collections.unmodifiableMap(coins);
    }

    public boolean isSatisfied() {
        return amount == 0;
    }

    public int totalNumberOfCoins() {
        return coins.values().stream().mapToInt(Integer::intValue).sum();
    }
}
