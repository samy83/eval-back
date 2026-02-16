package lu.post.eval.domain.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lu.post.eval.domain.model.AgesResponseBO;
import lu.post.eval.domain.model.PersonBO;
import lu.post.eval.domain.model.PersonsWithCountBO;
import lu.post.eval.domain.service.IPersonsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PersonsService implements IPersonsService {

    @Override
    public PersonsWithCountBO listAllPersons(List<PersonBO> persons) {
        return new PersonsWithCountBO(persons, persons.size());
    }

    @Override
    public AgesResponseBO getUniqueAges(List<PersonBO> persons) {
        int countInput = persons.size();
        
        List<Integer> uniqueAges = persons.stream()
                .map(person -> person.getAge().get())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        
        int countOutput = uniqueAges.size();
        
        return new AgesResponseBO(countInput, countOutput, uniqueAges);
    }
}
