package com.hazem_masarani.rps;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class ScoreController {
    
    private static Score score;

    public ScoreController() {
        this.score = new Score(30, 20, 10);
    }

    @GetMapping("/health-check")
    public String getHealthCheck() {
        return "OK";
    }

    @GetMapping("/score")
    public Score getScore() {
        return score;
    }

    @GetMapping("/score/{category}")
    public int getScoreByCategory(@PathVariable String category) {
        switch (category.toLowerCase()) {
            case "wins":
                return score.getWins();
            case "losses":
                return score.getLosses();
            case "ties":
                return score.getTies();
            default:
                throw new IllegalArgumentException("Invalid category: " + category);
        }
    }

    @PostMapping("/score/wins")
    public Score incrementWins() {
        score.setWins(score.getWins() + 1);
        return score;
    }

    @PostMapping("/score/losses")
    public Score incrementLosses() {
        score.setLosses(score.getLosses() + 1);
        return score;
    }

    @PostMapping("/score/ties")
    public Score incrementTies() {
        score.setTies(score.getTies() + 1);
        return score;
    }

    @PatchMapping("/score/wins")
    public Score patchWins(@RequestParam(name="new-value") int newValue) {
        score.setWins(newValue);
        return score;
    }

    @PutMapping("/score")
    public Score replaceScore(@RequestBody Score newScore) {
        score = newScore;
        return score;
    }

    @DeleteMapping("/score")
    public String deleteScore() {
        score = null;
        return "Score reset to zero.";
    }
}
