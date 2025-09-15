package com.example.crud.with.auth.Repo;


import com.example.crud.with.auth.Entity.JournalEntries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JournalEntryRepo extends JpaRepository<JournalEntries,Long> {


    List<JournalEntries>findByUserId(Long userId);


}
