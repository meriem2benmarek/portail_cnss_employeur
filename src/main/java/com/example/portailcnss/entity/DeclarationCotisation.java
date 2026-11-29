package com.example.portailcnss.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class DeclarationCotisation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private String libelle;
    private BigDecimal montantAmo;
    private BigDecimal cotisationPatronale;
    private BigDecimal cotisationSalariale;

    public DeclarationCotisation() {
    }

    public DeclarationCotisation(Long id, String reference, String libelle,
                                 BigDecimal montantAmo,
                                 BigDecimal cotisationPatronale,
                                 BigDecimal cotisationSalariale) {
        this.id = id;
        this.reference = reference;
        this.libelle = libelle;
        this.montantAmo = montantAmo;
        this.cotisationPatronale = cotisationPatronale;
        this.cotisationSalariale = cotisationSalariale;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public BigDecimal getMontantAmo() { return montantAmo; }
    public void setMontantAmo(BigDecimal montantAmo) { this.montantAmo = montantAmo; }

    public BigDecimal getCotisationPatronale() { return cotisationPatronale; }
    public void setCotisationPatronale(BigDecimal cotisationPatronale) { this.cotisationPatronale = cotisationPatronale; }

    public BigDecimal getCotisationSalariale() { return cotisationSalariale; }
    public void setCotisationSalariale(BigDecimal cotisationSalariale) { this.cotisationSalariale = cotisationSalariale; }
}