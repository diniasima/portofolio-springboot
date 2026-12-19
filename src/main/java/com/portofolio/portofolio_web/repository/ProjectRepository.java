package com.portofolio.portofolio_web.repository;

import com.portofolio.portofolio_web.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {}