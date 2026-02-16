package lu.post.eval.entrypoint.main.transformer;

import lu.post.eval.domain.model.AgesResponseBO;
import lu.post.gen.eval.application.model.AgesResponseOA;

public class ToAgesResponseOA {

    public static AgesResponseOA of(AgesResponseBO agesResponseBO) {
        return new AgesResponseOA()
                .countInput(agesResponseBO.getCountInput())
                .countOutput(agesResponseBO.getCountOutput())
                .ages(agesResponseBO.getAges());
    }
}
