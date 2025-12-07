package lab12.Task2;

public class Main {
    public static void main(String[] args) {
        Group<Integer> nestedGroup = new Group<>();
        nestedGroup
                .addTask(new Signature<>(System.out::println))
                .addTask(new Signature<>(x -> System.out.println(x * x)));

        Group<Integer> group = new Group<>();
        group.addTask(nestedGroup)
             .addTask(new Signature<>(x -> System.out.println(x * x * x)));

        group.apply(10);

        System.out.println("Group id: " + group.groupUuid);
        group.getTasks().forEach(task ->
                System.out.println(
                        "Task " + task.getId()
                        + " headers: " + task.getHeaders()
                )
        );
    }
}
