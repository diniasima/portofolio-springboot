package com.portofolio.portofolio_web.service;

import com.portofolio.portofolio_web.model.*;
import com.portofolio.portofolio_web.repository.ContactMessageRepository;
import com.portofolio.portofolio_web.repository.ProjectRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {

    private final ProjectRepository projectRepository;
    private final ContactMessageRepository messageRepository;

    private final Profile profile = new Profile(
            "Dini Agustin Simanjuntak", "202515021", "Teknologi Rekayasa Perangkat Lunak",
            "foto.jpg",
            "Halo! Saya mahasiswa TRPL yang menyukai pengembangan aplikasi, juga gemar baking dan cake decorating.",
            List.of("SMAN 1 Bengkalis", "Politeknik Kelapa Sawit Citra Widya Edukasi (2025 - Sekarang)"),
            "diniagustin@mhs.cwe.ac.id", "https://github.com/diniasima");

    private final List<Skill> skills = List.of(
            new Skill("Baking", "Menengah"),
            new Skill("Menggambar", "Menengah"),
            new Skill("Bernyanyi", "Menengah"),
            new Skill("Cake Decorating", "Mahir"),
            new Skill("Time Management", "Menengah"));

    public PortfolioService(ProjectRepository projectRepository,
                            ContactMessageRepository messageRepository) {
        this.projectRepository = projectRepository;
        this.messageRepository = messageRepository;
    }

    @PostConstruct
    public void isiDataAwal() {
        if (projectRepository.count() == 0) {
            projectRepository.save(new Project("Sistem Pengambilan Seragam",
                    "Aplikasi untuk mengelola pengambilan seragam mahasiswa.", "Java, MySQL"));
            projectRepository.save(new Project("Aplikasi Data Barang",
                    "Aplikasi untuk menambah, mengubah, menghapus, dan mencari data barang.", "Java, MySQL"));
            projectRepository.save(new Project("Personal Portfolio",
                    "Website untuk menampilkan profil, pendidikan, keahlian, dan hasil karya.",
                    "HTML, CSS, Java, Spring Boot"));
        }
    }

    public Profile getProfile() { return profile; }
    public List<Skill> getSkills() { return skills; }
    public List<Project> getProjects() { return projectRepository.findAll(); }

    public Optional<Project> getProject(Long id) {
        return projectRepository.findById(id);
    }

    public Project addProject(Project p) {
        p.setId(null);
        return projectRepository.save(p);
    }

    public Optional<Project> updateProject(Long id, Project data) {
        return projectRepository.findById(id).map(p -> {
            p.setJudul(data.getJudul());
            p.setDeskripsi(data.getDeskripsi());
            p.setTeknologi(data.getTeknologi());
            return projectRepository.save(p);
        });
    }

    public boolean deleteProject(Long id) {
        if (!projectRepository.existsById(id)) return false;
        projectRepository.deleteById(id);
        return true;
    }

    public ContactMessage saveMessage(ContactMessage m) {
        m.setId(null);
        return messageRepository.save(m);
    }
}