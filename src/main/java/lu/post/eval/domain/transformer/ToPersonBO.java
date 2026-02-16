package lu.post.eval.domain.transformer;

import lu.post.eval.domain.model.PersonAge;
import lu.post.eval.domain.model.PersonBO;
import lu.post.eval.domain.model.PersonName;
import lu.post.gen.eval.application.model.PersonOA;

import java.util.List;
import java.util.stream.Collectors;

public class ToPersonBO {
    public static List<PersonBO> of(List<PersonOA> personOAList) {
        return personOAList.stream().map(ToPersonBO::of).collect(Collectors.toList());

    }

    public static PersonBO of(PersonOA oa) {
        return new PersonBO(
                PersonName.of(oa.getName()),
                PersonAge.of(oa.getAge())
        );
    }
}
