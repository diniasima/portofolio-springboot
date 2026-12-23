package com.portofolio.portofolio_web.service;

import com.portofolio.portofolio_web.model.*;
import com.portofolio.portofolio_web.repository.ContactMessageRepository;
import com.portofolio.portofolio_web.repository.ProjectRepository;
import com.portofolio.portofolio_web.repository.SkillRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {

    private final ProjectRepository projectRepository;
    private final ContactMessageRepository messageRepository;
    private final SkillRepository skillRepository;

    private final Profile profile = new Profile(
            "Dini Agustin Simanjuntak", "202515021", "Teknologi Rekayasa Perangkat Lunak",
            "foto.jpg",
            "Halo! Saya mahasiswa TRPL yang menyukai pengembangan aplikasi, juga gemar baking dan cake decorating.",
            List.of("SMAN 1 Bengkalis", "Politeknik Kelapa Sawit Citra Widya Edukasi (2025 - Sekarang)"),
            "diniagustin@mhs.cwe.ac.id", "https://github.com/diniasima");

    public PortfolioService(ProjectRepository projectRepository,
                            ContactMessageRepository messageRepository,
                            SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.messageRepository = messageRepository;
        this.skillRepository = skillRepository;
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
        if (skillRepository.count() == 0) {
            skillRepository.save(new Skill("Baking", "Menengah"));
            skillRepository.save(new Skill("Menggambar", "Menengah"));
            skillRepository.save(new Skill("Bernyanyi", "Menengah"));
            skillRepository.save(new Skill("Cake Decorating", "Mahir"));
            skillRepository.save(new Skill("Time Management", "Menengah"));
        }
    }

    public Profile getProfile() { return profile; }

    // ===== SKILL =====
    public List<Skill> getSkills() { return skillRepository.findAll(); }

    public Optional<Skill> getSkill(Long id) {
        return skillRepository.findById(id);
    }

    public Skill addSkill(Skill s) {
        s.setId(null);
        return skillRepository.save(s);
    }

    public Optional<Skill> updateSkill(Long id, Skill data) {
        return skillRepository.findById(id).map(s -> {
            s.setNama(data.getNama());
            s.setTingkat(data.getTingkat());
            return skillRepository.save(s);
        });
    }

    public boolean deleteSkill(Long id) {
        if (!skillRepository.existsById(id)) return false;
        skillRepository.deleteById(id);
        return true;
    }

    // ===== PROJECT =====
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

    // ===== CONTACT =====
    public List<ContactMessage> getMessages() {
        return messageRepository.findAll();
    }

    public Optional<ContactMessage> getMessage(Long id) {
        return messageRepository.findById(id);
    }

    public ContactMessage saveMessage(ContactMessage m) {
        m.setId(null);
        return messageRepository.save(m);
    }

    public Optional<ContactMessage> updateMessage(Long id, ContactMessage data) {
        return messageRepository.findById(id).map(m -> {
            m.setNama(data.getNama());
            m.setEmail(data.getEmail());
            m.setPesan(data.getPesan());
            return messageRepository.save(m);
        });
    }

    public boolean deleteMessage(Long id) {
        if (!messageRepository.existsById(id)) return false;
        messageRepository.deleteById(id);
        return true;
    }
}