package com.alzateg.crud.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.alzateg.crud.dto.PersonaDto;
import com.alzateg.crud.util.PersonaUtilidades;

@Repository
public class PersonaDao {

    public PersonaDao() {
        PersonaUtilidades.inicializarLista();
    }

    public PersonaDto consultarPersonaIndividual(String documento) {
        PersonaDto personaVo = null;

        for (PersonaDto p : PersonaUtilidades.listaPersonas) {
            if (p.getDocumento().equals(documento)) {
                personaVo = new PersonaDto();
                personaVo.setDocumento(p.getDocumento());
                personaVo.setNombre(p.getNombre());
                personaVo.setTelefono(p.getTelefono());
                personaVo.setEdad(p.getEdad());
                personaVo.setProfesion(p.getProfesion());
                personaVo.setPassword(p.getPassword());
                personaVo.setTipo(p.getTipo());
            }
        }

        return personaVo;
    }

    public PersonaDto consultarPersonaIdProfesion(String documento, String profesion) {
        for (PersonaDto p : PersonaUtilidades.listaPersonas) {
            if (p.getDocumento().equals(documento) && p.getProfesion().equals(profesion)) {
                PersonaDto personaVo = new PersonaDto(
                        p.getDocumento(), p.getNombre(), p.getTelefono(),
                        p.getEdad(), p.getProfesion(), p.getPassword(), p.getTipo());
                return personaVo;
            }
        }
        return null;
    }

    public List<PersonaDto> obtenerListaPersonas() {
        return PersonaUtilidades.listaPersonas;
    }

    public PersonaDto registrarPersona(PersonaDto persona) {
        for (PersonaDto obj : PersonaUtilidades.listaPersonas) {
            if (obj.getDocumento().equals(persona.getDocumento())) {
                return null;
            }
        }
        persona.setPassword(persona.getDocumento());
        PersonaUtilidades.listaPersonas.add(persona);
        return persona;
    }

    public PersonaDto consultarLogin(String documento, String pass) {
        for (PersonaDto p : PersonaUtilidades.listaPersonas) {
            if (p.getDocumento().equals(documento) && p.getPassword().equals(pass)) {
                return p;
            }
        }
        return null;
    }

    public PersonaDto actualizarPersona(PersonaDto persona) {
        for (PersonaDto obj : PersonaUtilidades.listaPersonas) {
            if (obj.getDocumento().equals(persona.getDocumento())) {
                obj.setDocumento(persona.getDocumento());
                obj.setNombre(persona.getNombre());
                obj.setTelefono(persona.getTelefono());
                obj.setEdad(persona.getEdad());
                obj.setProfesion(persona.getProfesion());
                obj.setPassword(persona.getPassword());
                obj.setTipo(persona.getTipo());
                return obj;
            }
        }
        return null;
    }

    public boolean eliminarPersona(PersonaDto persona) {
        for (int i = 0; i < PersonaUtilidades.listaPersonas.size(); i++) {
            if (PersonaUtilidades.listaPersonas.get(i).getDocumento()
                    .equals(persona.getDocumento())) {
                PersonaUtilidades.listaPersonas.remove(i);
                return true;
            }
        }
        return false;
    }
}