package lu.post.eval.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class AgesResponseBO {

    private int countInput;

    private int countOutput;

    private List<Integer> ages;
}
