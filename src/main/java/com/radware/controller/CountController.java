package com.radware.controller;

import com.radware.model.WordStat;
import com.radware.service.WordCountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/count")
@CrossOrigin(origins = "http://localhost:3000")
public class CountController {

    private final WordCountService service;

    public CountController(WordCountService service) {
        this.service = service;
    }

    // ✅ Called only by ingestion service
    @PostMapping("/add")
    public ResponseEntity<?> addWord(@RequestBody Map<String, String> body) {
        String word = body.get("word");
        if (word == null || word.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Word is missing"));
        }
        service.addWord(word);
        return ResponseEntity.ok(Map.of("message", "Word added/updated", "word", word));
    }

    @GetMapping("/{word}")
    public ResponseEntity<?> getWord(@PathVariable("word") String word) {
        Optional<WordStat> stat = service.getWord(word);
        if (stat.isPresent()) {
            return ResponseEntity.ok(stat.get());
        } else {
            return ResponseEntity.status(404).body(Map.of("error", "Word not found", "word", word));
        }
    }
}
