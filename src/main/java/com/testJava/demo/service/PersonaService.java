package com.testJava.demo.service;

import com.testJava.demo.entity.PersonaEntity;

import java.util.List;

public interface PersonaService {
    public PersonaEntity createPersona(PersonaEntity persona);
    public PersonaEntity updatePersona(PersonaEntity persona);
    public boolean deletePersona(int id);
    public List<PersonaEntity> listPersonas();
}
