package com.example.crud.with.auth.Controller;

import com.example.crud.with.auth.DTO.JournalEntryDto;
import com.example.crud.with.auth.DTO.JournalEntryResponse;
import com.example.crud.with.auth.Entity.JournalEntries;
import com.example.crud.with.auth.Service.JournalEntriesService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3001")
public class JournalEntryController {

    private final JournalEntriesService journalentriesService;


    @PostMapping("/createEntry")
    public ResponseEntity<JournalEntries> createEntry(@RequestBody JournalEntryDto dto){
                JournalEntries entry=journalentriesService.createEntry(dto);
        JournalEntryResponse response = new JournalEntryResponse(
                entry.getId(),
                entry.getTitle(),
                entry.getContent(),
                entry.getAuthor(),
                entry.getCreatedAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(entry);

    }



}
