package lu.post.eval.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lu.post.eval.domain.exception.InvalidInputException;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode
public class PersonName {
    @EqualsAndHashCode.Exclude
    public String name;

    @EqualsAndHashCode.Include
    public String get() {

        return name;
    }

    public static PersonName of(String value) {
        validate(value);
        return new PersonName(value);
    }

    private static void validate(String value) {
        if (value == null) {
            throw new InvalidInputException("Person name can't be null");
        }
        if (value.trim().length() < 2) {
            throw new InvalidInputException("Too short name");
        }
    }
}
