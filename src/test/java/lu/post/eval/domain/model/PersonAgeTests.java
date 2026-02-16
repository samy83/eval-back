package lu.post.eval.domain.model;

import lu.post.eval.domain.exception.InvalidInputException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonAgeTests {

    @Test
    void itWorkEquals() {
        assertEquals(PersonAge.of(25), PersonAge.of(25));
    }



    @Test
    void notEquals() {
        assertNotEquals(PersonAge.of(25), PersonAge.of(26));
    }

    @Test
    void refuseNull() {
        Throwable exception = assertThrows(
                InvalidInputException.class,
                () -> PersonAge.of(null));
        assertEquals("Person age can't be null", exception.getMessage());
    }

    @Test
    void refuseNegative() {
        Throwable exception = assertThrows(
                InvalidInputException.class,
                () -> PersonAge.of(-12));
        assertEquals("Person age can't be negative", exception.getMessage());
    }


}
