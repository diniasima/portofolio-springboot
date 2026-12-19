package com.portofolio.portofolio_web.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String judul;

    @NotBlank
    @Column(length = 500)
    private String deskripsi;

    @NotBlank
    private String teknologi;

    public Project() {}

    public Project(String judul, String deskripsi, String teknologi) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.teknologi = teknologi;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    public String getTeknologi() { return teknologi; }
    public void setTeknologi(String teknologi) { this.teknologi = teknologi; }
}