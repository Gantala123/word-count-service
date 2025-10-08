package com.radware.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "WORD_STATS")
public class WordStat {

    @Id
    @Column(name = "WORD")
    private String word;

    @Column(name = "COUNT")
    private Integer count;

    @Column(name = "FIRST_SEEN")
    private LocalDateTime firstSeen;

    @Column(name = "LAST_SEEN")
    private LocalDateTime lastSeen;

    public WordStat() {}

    public WordStat(String word, Integer count, LocalDateTime firstSeen, LocalDateTime lastSeen) {
        this.word = word;
        this.count = count;
        this.firstSeen = firstSeen;
        this.lastSeen = lastSeen;
    }

    public String getWord() { return word; }
    public void setWord(String word) { this.word = word; }

    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }

    public LocalDateTime getFirstSeen() { return firstSeen; }
    public void setFirstSeen(LocalDateTime firstSeen) { this.firstSeen = firstSeen; }

    public LocalDateTime getLastSeen() { return lastSeen; }
    public void setLastSeen(LocalDateTime lastSeen) { this.lastSeen = lastSeen; }
}
