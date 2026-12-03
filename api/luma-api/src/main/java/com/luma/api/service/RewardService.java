
package com.luma.api.service;

import com.luma.api.entity.Reward;
import com.luma.api.repository.RewardRepository;
import com.luma.api.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RewardService {

    private final RewardRepository rewardRepository;
    private final UserRepository userRepository;

    public RewardService(
            RewardRepository rewardRepository,
            UserRepository userRepository) {

        this.rewardRepository = rewardRepository;
        this.userRepository = userRepository;
    }

    // READ: Mengambil semua rewards
    public List<Reward> getAllRewards() {
        return rewardRepository.findAll();
    }

    // READ: Mengambil reward berdasarkan ID
    public Reward getRewardById(Integer id) {
        return rewardRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Reward tidak ditemukan"
                        ));
    }

    // READ: Mengambil reward berdasarkan user ID
    public Reward getRewardByUserId(Integer userId) {
        return rewardRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Reward tidak ditemukan"
                        ));
    }

    // CREATE: Menambahkan reward
    public Reward createReward(Reward reward) {

        if (!userRepository.existsById(reward.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User tidak ditemukan"
            );
        }

        if (reward.getPoints() == null || reward.getPoints() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Points tidak boleh negatif atau kosong"
            );
        }

        return rewardRepository.save(reward);
    }

    // UPDATE: Mengubah reward
    public Reward updateReward(Integer id, Reward rewardDetails) {

        Reward existingReward = getRewardById(id);

        if (!userRepository.existsById(rewardDetails.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User tidak ditemukan"
            );
        }

        if (rewardDetails.getPoints() == null ||
                rewardDetails.getPoints() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Points tidak boleh negatif atau kosong"
            );
        }

        existingReward.setUserId(rewardDetails.getUserId());
        existingReward.setPoints(rewardDetails.getPoints());
        existingReward.setLevel(rewardDetails.getLevel());

        return rewardRepository.save(existingReward);
    }

    // DELETE: Menghapus reward
    public void deleteReward(Integer id) {

        Reward existingReward = getRewardById(id);

        rewardRepository.delete(existingReward);
    }
}
