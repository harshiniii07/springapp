package com.examly.springapp.service;

import com.examly.springapp.model.CampaignResponse;
import com.examly.springapp.repository.CampaignResponseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CampaignResponseService {
    @Autowired
    private CampaignResponseRepository campaignResponseRepository;

    public List<CampaignResponse> getResponsesByCampaignId(Long campaignId) {
        return campaignResponseRepository.findByCampaignId(campaignId);
    }
}
