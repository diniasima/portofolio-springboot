package com.portofolio.portofolio_web.controller;

import com.portofolio.portofolio_web.model.ContactMessage;
import com.portofolio.portofolio_web.model.Profile;
import com.portofolio.portofolio_web.model.Project;
import com.portofolio.portofolio_web.model.Skill;
import com.portofolio.portofolio_web.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService service;

    public ApiController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public Profile profile() {
        return service.getProfile();
    }

    // ===== SKILLS =====
    @GetMapping("/skills")
    public List<Skill> skills() {
        return service.getSkills();
    }

    @GetMapping("/skills/{id}")
    public ResponseEntity<Skill> skill(@PathVariable Long id) {
        return service.getSkill(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/skills")
    public ResponseEntity<Skill> tambahSkill(@Valid @RequestBody Skill s) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addSkill(s));
    }

    @PutMapping("/skills/{id}")
    public ResponseEntity<Skill> ubahSkill(@PathVariable Long id, @Valid @RequestBody Skill s) {
        return service.updateSkill(id, s)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/skills/{id}")
    public ResponseEntity<Void> hapusSkill(@PathVariable Long id) {
        return service.deleteSkill(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    // ===== PROJECTS =====
    @GetMapping("/projects")
    public List<Project> projects() {
        return service.getProjects();
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<Project> project(@PathVariable Long id) {
        return service.getProject(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> tambah(@Valid @RequestBody Project p) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addProject(p));
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<Project> ubah(@PathVariable Long id, @Valid @RequestBody Project p) {
        return service.updateProject(id, p)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> hapus(@PathVariable Long id) {
        return service.deleteProject(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    // ===== CONTACT =====
    @GetMapping("/contact")
    public List<ContactMessage> daftarPesan() {
        return service.getMessages();
    }

    @GetMapping("/contact/{id}")
    public ResponseEntity<ContactMessage> pesan(@PathVariable Long id) {
        return service.getMessage(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/contact")
    public ResponseEntity<ContactMessage> kontak(@Valid @RequestBody ContactMessage m) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveMessage(m));
    }

    @PutMapping("/contact/{id}")
    public ResponseEntity<ContactMessage> ubahPesan(@PathVariable Long id,
                                                    @Valid @RequestBody ContactMessage m) {
        return service.updateMessage(id, m)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/contact/{id}")
    public ResponseEntity<Void> hapusPesan(@PathVariable Long id) {
        return service.deleteMessage(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}