package lu.post.eval.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;

@RequiredArgsConstructor
@Getter
public class PersonBO {

    @NonNull
    private PersonName name;

    @NonNull
    private PersonAge age;
}
