package com.technicaldecode.journalApp.controller;

import com.technicaldecode.journalApp.entity.JournalEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final Map<Long, JournalEntity> journalEntries = new HashMap<>();

    @GetMapping
    public ArrayList<JournalEntity> getAll()
    {
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntity newEntity)
    {
        journalEntries.put(newEntity.getId(), newEntity);
        return true;
    }

    @GetMapping("/{id}")
    public JournalEntity getEntryById(@PathVariable Long id)
    {
        return journalEntries.get(id);
    }

    @DeleteMapping("/{id}")
    public boolean deleteEntry(@PathVariable Long id){
        journalEntries.remove(id);
        return true;
    }

    @PutMapping("/{id}")
    public boolean updateEntry(@PathVariable Long id, @RequestBody JournalEntity newEntity){
        journalEntries.put(id, newEntity);
        return true;
    }
}
