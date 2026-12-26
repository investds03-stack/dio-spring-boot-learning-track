package dio.budgeting.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionTest {

    @Test
    void rejectsNonPositiveAmounts() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction("Groceries", 0, Category.GROCERIES)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction("Groceries", -1, Category.GROCERIES))
        );
    }

    @Test
    void rejectsNullOrBlankDescriptions() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction(null, 100, Category.GROCERIES)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction("", 100, Category.GROCERIES)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction(" ", 100, Category.GROCERIES))
        );
    }
}
