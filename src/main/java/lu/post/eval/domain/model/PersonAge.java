package lu.post.eval.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lu.post.eval.domain.exception.InvalidInputException;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode
public class PersonAge {
    @EqualsAndHashCode.Exclude
    public Integer age;

    @EqualsAndHashCode.Include
    public Integer get() {

        return age;
    }

    public static PersonAge of(Integer value) {
        validate(value);
        return new PersonAge(value);
    }

    private static void validate(Integer value) {
        if (value == null) {
            throw new InvalidInputException("Person age can't be null");
        }
        if (value < 0) {
            throw new InvalidInputException("Person age can't be negative");
        }
    }
}
