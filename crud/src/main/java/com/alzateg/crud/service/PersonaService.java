package com.alzateg.crud.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.alzateg.crud.dao.PersonaDao;
import com.alzateg.crud.dto.PersonaDto;

@Service
public class PersonaService {

    private final PersonaDao personaDao;

    
    public PersonaService(PersonaDao personaDao) {
        this.personaDao = personaDao;
    }

    public PersonaDto obtenerPersonaPorDocumento(String documento) {
        return personaDao.consultarPersonaIndividual(documento);
    }

    public PersonaDto consultarPersonaIdProfesion(String documento, String profesion) {
        return personaDao.consultarPersonaIdProfesion(documento, profesion);
    }

    public List<PersonaDto> obtenerListaPersonas() {
        return personaDao.obtenerListaPersonas();
    }

    public PersonaDto registrarPersona(PersonaDto persona) {
        if (persona == null
                || persona.getDocumento() == null
                || persona.getDocumento().isEmpty()) {
            return null;
        }
        return personaDao.registrarPersona(persona);
    }

    public PersonaDto consultarLogin(PersonaDto persona) {
        if (persona == null
                || persona.getDocumento() == null
                || persona.getDocumento().isEmpty()) {
            return null;
        }
        return personaDao.consultarLogin(persona.getDocumento(), persona.getPassword());
    }

    public PersonaDto actualizarPersona(PersonaDto persona) {
        if (persona == null
                || persona.getDocumento() == null
                || persona.getDocumento().isEmpty()) {
            return null;
        }

        PersonaDto personaExistente =
                personaDao.consultarPersonaIndividual(persona.getDocumento());
        if (personaExistente == null) {
            return null;
        }
        return personaDao.actualizarPersona(persona);
    }

    public boolean eliminarPersona(String documento) {
        PersonaDto personaExistente =
                personaDao.consultarPersonaIndividual(documento);
        if (personaExistente == null) {
            return false;
        }
        return personaDao.eliminarPersona(personaExistente);
    }
}