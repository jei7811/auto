package com.kedu.guestbook.repo;

import com.kedu.guestbook.model.Entry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntryRepository extends JpaRepository<Entry, Long> { }
