package com.radware.service;

import com.radware.model.WordStat;
import com.radware.repository.WordCountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class WordCountService {

    private final WordCountRepository repository;

    public WordCountService(WordCountRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void addWord(String word) {
        WordStat stat = repository.findById(word)
                .orElse(new WordStat(word, 0, LocalDateTime.now(), LocalDateTime.now()));
        stat.setCount(stat.getCount() + 1);
        stat.setLastSeen(LocalDateTime.now());
        repository.save(stat);
    }


    @Transactional(readOnly = true)
    public Optional<WordStat> getWord(String word) {
        return repository.findById(word);
    }

    @Transactional(readOnly = true)
    public Iterable<WordStat> getAllWords() {
        return repository.findAll();
    }
}
