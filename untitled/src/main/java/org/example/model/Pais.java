package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "pais")
public class Pais {

    @Id
    private String id_pais;

    private String nome;
    private String[] partidos;
    private String org;

    @DBRef
    @JsonIgnore
    private Presidente presidente;

    // Campo auxiliar para recibir/enviar solo el ID en el JSON
    @Transient
    private String presidenteIdRequest;

    public Pais() {}

    public Pais(String nome, String[] partidos, String org) {
        this.nome = nome;
        this.partidos = partidos;
        this.org = org;
    }

    public String getId_pais() {
        return id_pais;
    }

    public void setId_pais(String id_pais) {
        this.id_pais = id_pais;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String[] getPartidos() {
        return partidos;
    }

    public void setPartidos(String[] partidos) {
        this.partidos = partidos;
    }

    public String getOrg() {
        return org;
    }

    public void setOrg(String org) {
        this.org = org;
    }

    public Presidente getPresidente() {
        return presidente;
    }

    public void setPresidente(Presidente presidente) {
        this.presidente = presidente;
    }

    // GETTER JSON: Cuando enviamos el Pokemon al frontend, enviamos el ID del adestrador
    @JsonProperty("id_presidente")
    public String getIdpresidente() {
        // Si tenemos el objeto cargado, devolvemos su ID. Si no, devolvemos el temporal.
        if (this.presidente != null) {
            return this.presidente.getId_presidente();
        }
        return this.presidenteIdRequest;
    }

    // SETTER JSON: Cuando recibimos un JSON para crear/editar, guardamos el ID temporalmente
    @JsonProperty("id_presidente")
    public void setIdpresidente(String idPresidente) {
        this.presidenteIdRequest = idPresidente;
    }
}