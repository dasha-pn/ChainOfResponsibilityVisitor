package lab12.Task2;

import java.util.function.Consumer;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Signature<T> extends Task<T> {
    private final Consumer<T> consumer;

    @Override
    public void apply(T arg) {
        this.freeze();
        consumer.accept(arg);
    }
}
