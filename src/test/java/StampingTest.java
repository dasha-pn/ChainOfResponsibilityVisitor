import org.junit.jupiter.api.Test;

import lab12.Task2.Group;
import lab12.Task2.Signature;

import static org.junit.jupiter.api.Assertions.*;

public class StampingTest {

    @Test
    void testGroupStamping() {
        Group<Integer> group = new Group<>();
        Signature<Integer> sig1 = new Signature<>(x -> {});
        Signature<Integer> sig2 = new Signature<>(x -> {});

        group.addTask(sig1).addTask(sig2);

        group.apply(42);

        assertNotNull(group.groupUuid);
        assertEquals(group.groupUuid, group.getHeader("group_id"));

        assertEquals(group.groupUuid, sig1.getHeader("group_id"));
        assertEquals(group.groupUuid, sig2.getHeader("group_id"));

        assertNotNull(sig1.getId());
        assertNotNull(sig2.getId());
    }

    @Test
    void testNestedGroupStamping() {
        Group<Integer> nested = new Group<>();
        Signature<Integer> innerSig = new Signature<>(x -> {});
        nested.addTask(innerSig);

        Group<Integer> outer = new Group<>();
        outer.addTask(nested);

        outer.apply(1);

        assertNotNull(outer.groupUuid);
        assertEquals(outer.groupUuid, outer.getHeader("group_id"));

        assertEquals(outer.groupUuid, nested.getHeader("group_id"));
        assertEquals(outer.groupUuid, innerSig.getHeader("group_id"));
    }
}
