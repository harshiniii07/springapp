package com.examly.springapp.repository;

import com.examly.springapp.model.CampaignResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CampaignResponseRepository extends JpaRepository<CampaignResponse, Long> {
    List<CampaignResponse> findByCampaignId(Long campaignId);
}
