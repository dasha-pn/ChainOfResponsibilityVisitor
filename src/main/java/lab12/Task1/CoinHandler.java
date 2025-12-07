package lab12.Task1;

public class CoinHandler extends DispenseHandler {
    private final int denomination;

    public CoinHandler(int denomination) {
        if (denomination <= 0) {
            throw new IllegalArgumentException("Denomination must be positive");
        }
        this.denomination = denomination;
    }

    @Override
    protected void process(ChangeRequest request) {
        int amount = request.getAmount();
        int count = amount / denomination;
        if (count > 0) {
            request.addCoins(denomination, count);
            request.subtract(count * denomination);
        }
    }
}
