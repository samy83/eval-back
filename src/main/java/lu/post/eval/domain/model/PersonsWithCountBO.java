package lu.post.eval.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.lang.NonNull;

import java.util.List;

@AllArgsConstructor
@Getter
public class PersonsWithCountBO {

    private List<PersonBO> persons;

    private int count;
}
