//package com.example.demo.controller;
//
//import com.example.demo.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.sql.SQLOutput;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal")
//public class JournalEntryController {
//    private Map<Long, JournalEntry> journalEntries = new HashMap<>(); // This is table
//
//    @GetMapping
//    List<JournalEntry> getAll(){ //[GET] http://localhost:8080/journal
//        return new ArrayList<>(journalEntries.values());
//    }
//    @PostMapping
//    public void CreateEntry(@RequestBody JournalEntry myEntry){ //[POST] http://localhost:8080/journal
//        journalEntries.put(myEntry.getId(),myEntry);
//        System.out.println("The entry has bean created");
//    }
//    @GetMapping("id/{myId}") //[GET] http://localhost:8080/journal/id/3
//    public JournalEntry getJournalEntryById(@PathVariable Long myId){
//        return journalEntries.get(myId);
//    }
//    @DeleteMapping("/id/{myId}") //[DELETE] http://localhost:8080/journal/id/3
//    public boolean deleteEntryById(@PathVariable Long myId) {
//        journalEntries.remove(myId);
//        return true;
//    }
//}
