package lu.post.eval.domain.model;

import lu.post.eval.domain.exception.InvalidInputException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonNameTests {

    @Test
    void itWorkEquals() {
        assertEquals(PersonName.of("foo"), PersonName.of("foo"));
    }



    @Test
    void notEquals() {
        assertNotEquals(PersonName.of("foo"), PersonName.of("bar"));
    }

    @Test
    void refuseNull() {
        Throwable exception = assertThrows(
                InvalidInputException.class,
                () -> PersonName.of(null));
        assertEquals("Person name can't be null", exception.getMessage());
    }

    @Test
    void refuseTooShort() {
        Throwable exception = assertThrows(
                InvalidInputException.class,
                () -> PersonName.of("a"));
        assertEquals("Too short name", exception.getMessage());
    }


}
