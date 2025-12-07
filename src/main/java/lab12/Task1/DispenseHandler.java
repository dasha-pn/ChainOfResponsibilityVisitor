package lab12.Task1;

public abstract class DispenseHandler {
    protected DispenseHandler next;

    public DispenseHandler linkWith(DispenseHandler next) {
        this.next = next;
        return next;
    }

    public void handle(ChangeRequest request) {
        process(request);
        if (!request.isSatisfied()) {
            if (next != null) {
                next.handle(request);
            } else {
                throw new IllegalArgumentException(
                        "Cannot provide exact amount, remaining: " + request.getAmount());
            }
        }
    }

    protected abstract void process(ChangeRequest request);
}

