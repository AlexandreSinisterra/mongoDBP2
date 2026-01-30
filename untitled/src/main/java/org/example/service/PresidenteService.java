package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Presidente;
import org.example.repository.PresidenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class PresidenteService {

    private final PresidenteRepository presidenteRepository;

    @Autowired
    public PresidenteService(PresidenteRepository presidenteRepository) {
        this.presidenteRepository = presidenteRepository;
    }

    @Transactional
    public Presidente savePresidente(Presidente presidente) {
        return presidenteRepository.save(presidente);
    }

    @Transactional
    public Presidente updatePresidente(String id, Presidente presidente) {
        Presidente presidenteExistente = presidenteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Presidente no encontrado")
                );

        presidenteExistente.setNome(presidente.getNome());
        presidenteExistente.setPartido(presidente.getPartido());
        presidenteExistente.setIdade(presidente.getIdade());

        return presidenteRepository.save(presidenteExistente);
    }

    public List<Presidente> getAllPresidentes() {
        return presidenteRepository.findAll();
    }

    public Optional<Presidente> getPresidenteById(String id) {
        return presidenteRepository.findById(id);
    }

    public boolean deletePresidenteById(String id) {
        if (presidenteRepository.existsById(id)) {
            presidenteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Nuevo método para importar presidentes desde JSON
    public void importarPresidentesDesdeJson() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File file = new ClassPathResource("presidentes.json").getFile();
            Presidente[] presidentes = mapper.readValue(file, Presidente[].class);
            presidenteRepository.saveAll(Arrays.asList(presidentes));
        } catch (Exception e) {
            throw new RuntimeException("Error al importar presidentes desde JSON", e);
        }
    }
}
