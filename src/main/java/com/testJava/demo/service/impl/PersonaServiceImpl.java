package com.testJava.demo.service.impl;

import com.testJava.demo.entity.PersonaEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.testJava.demo.repository.PersonaRepository;
import com.testJava.demo.service.PersonaService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PersonaServiceImpl implements PersonaService {
    private final PersonaRepository personaRepository;
    @Override
    public PersonaEntity createPersona(PersonaEntity persona) {
        return personaRepository.save(persona);
    }

    @Override
    public PersonaEntity updatePersona(PersonaEntity persona) {
        Optional<PersonaEntity> personaEntity = personaRepository.findById(persona.getId());
        if(personaEntity.isPresent()){
            return personaRepository.save(persona);
        }else{
            return new PersonaEntity();
        }

    }

    @Override
    public boolean deletePersona(int id) {
        Optional<PersonaEntity> persona = personaRepository.findById(id);
        if(persona.isPresent()){
            personaRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public List<PersonaEntity> listPersonas() {
        return personaRepository.findAll();
    }
}
