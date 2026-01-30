package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Pais;
import org.example.model.Presidente;
import org.example.repository.PaisRepository;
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
public class PaisService {

    private final PaisRepository paisRepository;
    private final PresidenteRepository presidenteRepository;

    @Autowired
    public PaisService(PaisRepository paisRepository, PresidenteRepository presidenteRepository) {
        this.paisRepository = paisRepository;
        this.presidenteRepository = presidenteRepository;
    }

    @Transactional
    public Pais savePais(Pais pais) {
        String idPresidente = pais.getIdpresidente();

        if (idPresidente == null || idPresidente.isEmpty()) {
            throw new RuntimeException("El país debe tener un presidente");
        }

        Presidente presidente = presidenteRepository.findById(idPresidente)
                .orElseThrow(() ->
                        new RuntimeException("Presidente " + idPresidente + " no encontrado")
                );

        pais.setPresidente(presidente);

        return paisRepository.save(pais);
    }

    @Transactional
    public Pais updatePais(String id, Pais nuevoPais) {
        Pais pais = paisRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("País no encontrado: " + id)
                );

        pais.setNome(nuevoPais.getNome());
        pais.setPartidos(nuevoPais.getPartidos());
        pais.setOrg(nuevoPais.getOrg());

        String nuevoIdPresidente = nuevoPais.getIdpresidente();

        if (nuevoIdPresidente != null && !nuevoIdPresidente.isEmpty()) {
            Presidente nuevoPresidente = presidenteRepository.findById(nuevoIdPresidente)
                    .orElseThrow(() ->
                            new RuntimeException("Nuevo presidente no encontrado")
                    );

            pais.setPresidente(nuevoPresidente);
        }

        return paisRepository.save(pais);
    }

    // Nuevo método para importar países desde JSON
    public void importarPaisesDesdeJson() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File file = new ClassPathResource("paises.json").getFile();
            Pais[] paises = mapper.readValue(file, Pais[].class);

            // Validar que cada país tenga un presidente existente
            for (Pais p : paises) {
                if (p.getIdpresidente() == null || p.getIdpresidente().isEmpty()) {
                    throw new RuntimeException("El país " + p.getNome() + " no tiene un presidente asignado en JSON");
                }

                Presidente presidente = presidenteRepository.findById(p.getIdpresidente())
                        .orElseThrow(() -> new RuntimeException("Presidente " + p.getIdpresidente() + " no encontrado para el país " + p.getNome()));
                p.setPresidente(presidente);
            }

            paisRepository.saveAll(Arrays.asList(paises));

        } catch (Exception e) {
            throw new RuntimeException("Error al importar países desde JSON", e);
        }
    }

    public List<Pais> getAllPaises() {
        return paisRepository.findAll();
    }

    public Optional<Pais> getPaisById(String id) {
        return paisRepository.findById(id);
    }

    public boolean deletePaisById(String id) {
        if (paisRepository.existsById(id)) {
            paisRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
