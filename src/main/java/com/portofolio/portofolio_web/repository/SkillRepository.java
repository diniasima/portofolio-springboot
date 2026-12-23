package com.portofolio.portofolio_web.repository;

import com.portofolio.portofolio_web.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillRepository extends JpaRepository<Skill, Long> {
}