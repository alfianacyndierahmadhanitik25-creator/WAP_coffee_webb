
package com.luma.api.controller;

import com.luma.api.entity.Reward;
import com.luma.api.service.RewardService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    // READ: Mengambil semua rewards
    @GetMapping
    public ResponseEntity<List<Reward>> getAllRewards() {

        return ResponseEntity.ok(
                rewardService.getAllRewards()
        );
    }

    // READ: Mengambil reward berdasarkan ID
    @GetMapping("/{id}")
    public ResponseEntity<Reward> getRewardById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                rewardService.getRewardById(id)
        );
    }

    // READ: Mengambil reward berdasarkan user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<Reward> getRewardByUserId(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(
                rewardService.getRewardByUserId(userId)
        );
    }

    // CREATE: Menambahkan reward
    @PostMapping
    public ResponseEntity<Reward> createReward(
            @RequestBody Reward reward) {

        Reward newReward = rewardService.createReward(reward);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newReward);
    }

    // UPDATE: Mengubah reward
    @PutMapping("/{id}")
    public ResponseEntity<Reward> updateReward(
            @PathVariable Integer id,
            @RequestBody Reward reward) {

        return ResponseEntity.ok(
                rewardService.updateReward(id, reward)
        );
    }

    // DELETE: Menghapus reward
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReward(
            @PathVariable Integer id) {

        rewardService.deleteReward(id);

        return ResponseEntity.noContent().build();
    }
}
