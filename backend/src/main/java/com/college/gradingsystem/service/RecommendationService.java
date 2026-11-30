package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.RecommendationDTO;
import com.college.gradingsystem.entity.Recommendation;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.RecommendationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final RecommendationRepository recommendationRepository;

    public RecommendationService(RecommendationRepository recommendationRepository) {
        this.recommendationRepository = recommendationRepository;
    }

    public List<RecommendationDTO> getRecommendationsByStudent(Long studentId) {
        return recommendationRepository.findByStudentIdOrderByCreatedAtDesc(studentId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void markAsRead(Long recommendationId) {
        Recommendation rec = recommendationRepository.findById(recommendationId)
                .orElseThrow(() -> new ResourceNotFoundException("Recommendation not found with ID: " + recommendationId));
        rec.setIsRead(true);
        recommendationRepository.save(rec);
    }

    public RecommendationDTO mapToDTO(Recommendation rec) {
        return RecommendationDTO.builder()
                .id(rec.getId())
                .studentId(rec.getStudent().getId())
                .studentName(rec.getStudent().getName())
                .rollNumber(rec.getStudent().getRollNumber())
                .predictionId(rec.getPrediction() != null ? rec.getPrediction().getId() : null)
                .recommendationText(rec.getRecommendationText())
                .recommendationType(rec.getRecommendationType())
                .priority(rec.getPriority())
                .isRead(rec.getIsRead())
                .createdAt(rec.getCreatedAt())
                .build();
    }
}
