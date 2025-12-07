package lab12.Task2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Group<T> extends Task<T> {
    public String groupUuid;
    private List<Task<T>> tasks;

    public Group<T> addTask(Task<T> task) {
        if (tasks == null) {
            tasks = new ArrayList<>();
        }
        tasks.add(task);
        return this;
    }

    public List<Task<T>> getTasks() {
        return tasks == null ? List.of() : Collections.unmodifiableList(tasks);
    }

    @Override
    public void freeze() {
        super.freeze();

        if (groupUuid == null) {
            groupUuid = UUID.randomUUID().toString();
            setHeader("group_id", groupUuid);
        }

        if (tasks != null) {
            for (Task<T> task : tasks) {
                task.freeze();
                task.setHeader("group_id", groupUuid);

                if (task instanceof Group<?>) {
                    ((Group<?>) task).setHeader("group_id", groupUuid);
                    ((Group<?>) task).groupUuid = this.groupUuid;
                }
            }
        }
    }

    @Override
    public void apply(T arg) {
        this.freeze();

        if (tasks == null) return;

        tasks = Collections.unmodifiableList(tasks);
        for (Task<T> task : tasks) {
            task.apply(arg);
        }
    }
}
