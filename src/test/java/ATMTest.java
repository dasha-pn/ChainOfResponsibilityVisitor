import org.junit.jupiter.api.Test;

import lab12.Task1.ATM;
import lab12.Task1.ChangeRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ATMTest {

    @Test
    void testExactChange() {
        ATM atm = new ATM(List.of(50, 20, 10, 5, 1));
        ChangeRequest req = atm.withdraw(137);

        assertTrue(req.isSatisfied());
        assertEquals(7, req.totalNumberOfCoins());
        assertEquals(2, req.getCoins().get(50));
        assertEquals(1, req.getCoins().get(20));
        assertEquals(1, req.getCoins().get(10));
        assertEquals(1, req.getCoins().get(5));
        assertEquals(2, req.getCoins().get(1));
    }

    @Test
    void testImpossibleAmount() {
        ATM atm = new ATM(List.of(7, 4));
        assertThrows(IllegalArgumentException.class,
                () -> atm.withdraw(5));
    }
}
