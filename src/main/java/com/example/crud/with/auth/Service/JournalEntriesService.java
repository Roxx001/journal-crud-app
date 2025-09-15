package com.example.crud.with.auth.Service;

import com.example.crud.with.auth.DTO.JournalEntryDto;
import com.example.crud.with.auth.Entity.JournalEntries;
import com.example.crud.with.auth.Entity.User;
import com.example.crud.with.auth.Repo.JournalEntryRepo;
import com.example.crud.with.auth.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class JournalEntriesService {

    private final JournalEntryRepo journalEntryRepo;
    private final UserRepo userRepo;




        private String getCurrentUserName(){
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            if(auth != null && auth.isAuthenticated()){
                return auth.getName();
            }
            throw new RuntimeException("user is Not authenticated");


        }

    public JournalEntries createEntry(JournalEntryDto dto){

            String userName = getCurrentUserName();
            User user=userRepo.findByUserName(userName)
                    .orElseThrow(()-> new RuntimeException("couldn`t find UserName"));



        JournalEntries journal=new JournalEntries();

        journal.setAuthor(userName);
        journal.setContent(dto.getContent());
        journal.setTitle(dto.getTitle());
        journal.setCreatedAt(LocalDateTime.now());
        journal.setUser(user);



        return journalEntryRepo.save(journal);









    }

}
