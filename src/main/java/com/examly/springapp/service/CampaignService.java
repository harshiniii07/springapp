package com.examly.springapp.service;

import com.examly.springapp.model.Campaign;
import com.examly.springapp.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CampaignService {
    @Autowired
    private CampaignRepository campaignRepository;

    public Campaign createCampaign(Campaign campaign) {
        return campaignRepository.save(campaign);
    }

    public List<Campaign> getActiveCampaigns() {
        return campaignRepository.findByActiveTrue();
    }

    public Optional<Campaign> updateCampaign(Long id, Campaign campaign) {
        return campaignRepository.findById(id).map(existing -> {
            existing.setName(campaign.getName());
            existing.setDescription(campaign.getDescription());
            existing.setActive(campaign.isActive());
            existing.setStartDate(campaign.getStartDate());
            existing.setEndDate(campaign.getEndDate());
            return campaignRepository.save(existing);
        });
    }

    public Optional<Campaign> getCampaignById(Long id) {
        return campaignRepository.findById(id);
    }
}
