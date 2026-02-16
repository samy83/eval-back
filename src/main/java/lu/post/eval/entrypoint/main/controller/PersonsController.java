package lu.post.eval.entrypoint.main.controller;

import lombok.RequiredArgsConstructor;
import lu.post.eval.domain.service.IPersonsService;
import lu.post.eval.domain.transformer.ToPersonBO;
import lu.post.eval.entrypoint.main.transformer.ToAgesResponseOA;
import lu.post.eval.entrypoint.main.transformer.ToPersonsWithCountOA;
import lu.post.gen.eval.application.controllers.PersonsControllerApi;
import lu.post.gen.eval.application.model.AgesResponseOA;
import lu.post.gen.eval.application.model.PersonOA;
import lu.post.gen.eval.application.model.PersonsWithCountOA;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class PersonsController implements PersonsControllerApi {

    private final IPersonsService personsService;


    @Override
    public ResponseEntity<PersonsWithCountOA> displayPersons(List<PersonOA> personOAList) {
        return new ResponseEntity<>(
                ToPersonsWithCountOA.of(
                        personsService.listAllPersons(ToPersonBO.of(personOAList))
                ),
                HttpStatus.OK);
    }

    @Override
    public ResponseEntity<AgesResponseOA> getAges(List<PersonOA> personOAList) {
        return new ResponseEntity<>(
                ToAgesResponseOA.of(
                        personsService.getUniqueAges(ToPersonBO.of(personOAList))
                ),
                HttpStatus.OK);
    }
}
