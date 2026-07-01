package net.engineeringdigest.journalApp.service;


import net.engineeringdigest.journalApp.Entity.JournalEntryEntity;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.Repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository  journalEntryRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveNewUser(JournalEntryEntity journalEntry, String username){
        try {
            User user=userService.findByUserName(username);
            journalEntry.setDate(LocalDateTime.now());

            journalEntryRepository.save(journalEntry);
            JournalEntryEntity saved=journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);

            userService.saveUser(user);
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error occured while saving the entry",e);
        }

    }

    public void saveEntry(JournalEntryEntity journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntryEntity> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntryEntity> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(ObjectId id, String username){
        boolean removed=false;
        try {
            User user=userService.findByUserName(username);
            removed=user.getJournalEntries().removeIf(x -> x.getId().equals(id));
            if(removed){
                userService.saveUser(user);
                journalEntryRepository.deleteById(id);
            }
            return removed;
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error occurred while deleting the entry.", e);
        }


    }
   /* public List<JournalEntryEntity> findByUserName(String userName){

    }*/


}
