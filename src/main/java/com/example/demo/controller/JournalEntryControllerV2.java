package com.example.demo.controller;

import com.example.demo.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @GetMapping
    List<JournalEntry> getAll(){ //[GET] http://localhost:8080/journal
        return null;
    }
    @PostMapping
    public void CreateEntry(@RequestBody JournalEntry myEntry){ //[POST] http://localhost:8080/journal

    }
    @GetMapping("id/{myId}") //[GET] http://localhost:8080/journal/id/3
    public JournalEntry getJournalEntryById(@PathVariable Long myId){
        return null;
    }
    @DeleteMapping("/id/{myId}") //[DELETE] http://localhost:8080/journal/id/3
    public boolean deleteEntryById(@PathVariable Long myId) {
        return true;
    }
}
