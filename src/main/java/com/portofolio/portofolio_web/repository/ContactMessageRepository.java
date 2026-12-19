package com.portofolio.portofolio_web.repository;

import com.portofolio.portofolio_web.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {}