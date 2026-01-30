package org.example;

import org.example.model.Pais;
import org.example.model.Presidente;
import org.example.service.PaisService;
import org.example.service.PresidenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Secuencia implements CommandLineRunner {

    @Autowired
    private PaisService paisService;

    @Autowired
    private PresidenteService presidenteService;

    @Override
    public void run(String... args) {

        System.out.println("INICIO");

        System.out.println("Importando presidentes desde JSON");
        presidenteService.importarPresidentesDesdeJson();

        System.out.println("Importando países desde JSON");
        paisService.importarPaisesDesdeJson();

        System.out.println("Leyendo todos los países:");
        List<Pais> paises = paisService.getAllPaises();
        paises.forEach(p ->
                System.out.println("País: " + p.getNome() + " - Presidente: " + p.getPresidente().getNome())
        );

        if (!paises.isEmpty()) {
            Pais pais = paises.get(0);
            System.out.println("Modificando datos del país: " + pais.getNome());
            pais.setOrg("OTAN");
            paisService.updatePais(pais.getId_pais(), pais);

            System.out.println("Leyendo datos modificados:");
            paisService.getPaisById(pais.getId_pais())
                    .ifPresent(p ->
                            System.out.println(
                                    "País modificado: " + p.getNome() + " - Org: " + p.getOrg()
                            )
                    );
        }

        System.out.println("Eliminando todos los datos importados");
        paises.forEach(p -> paisService.deletePaisById(p.getId_pais()));
        presidenteService.getAllPresidentes().forEach(pr -> presidenteService.deletePresidenteById(pr.getId_presidente()));

        System.out.println("FIN");
    }
}
