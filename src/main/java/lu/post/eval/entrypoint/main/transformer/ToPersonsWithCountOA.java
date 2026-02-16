package lu.post.eval.entrypoint.main.transformer;

import lu.post.eval.domain.model.PersonBO;
import lu.post.eval.domain.model.PersonsWithCountBO;
import lu.post.gen.eval.application.model.PersonOA;
import lu.post.gen.eval.application.model.PersonsWithCountOA;

import java.util.stream.Collectors;

public class ToPersonsWithCountOA {

    public static PersonsWithCountOA of(PersonsWithCountBO personsWithCountBO) {
        return new PersonsWithCountOA()
                .persons(personsWithCountBO.getPersons().stream()
                        .map(ToPersonsWithCountOA::of)
                        .collect(Collectors.toList()))
                .count(personsWithCountBO.getCount());
    }

    private static PersonOA of(PersonBO personBO) {
        return new PersonOA()
                .name(personBO.getName().get())
                .age(personBO.getAge().get());
    }
}
