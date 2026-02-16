package lu.post.eval.domain.service;

import lu.post.eval.domain.model.AgesResponseBO;
import lu.post.eval.domain.model.PersonBO;
import lu.post.eval.domain.model.PersonsWithCountBO;

import java.util.List;

public interface IPersonsService {

    PersonsWithCountBO listAllPersons(List<PersonBO> persons);

    AgesResponseBO getUniqueAges(List<PersonBO> persons);
}
