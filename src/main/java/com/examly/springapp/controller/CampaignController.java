package com.examly.springapp.controller;

import com.examly.springapp.model.Campaign;
import com.examly.springapp.model.CampaignResponse;
import com.examly.springapp.service.CampaignService;
import com.examly.springapp.service.CampaignResponseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CampaignController {
    @Autowired
    private CampaignService campaignService;
    @Autowired
    private CampaignResponseService campaignResponseService;

    @PostMapping("/campaigns")
    public Campaign createCampaign(@RequestBody Campaign campaign) {
        return campaignService.createCampaign(campaign);
    }

    @GetMapping("/campaigns")
    public List<Campaign> getActiveCampaigns() {
        return campaignService.getActiveCampaigns();
    }

    @PutMapping("/campaigns/{id}")
    public Optional<Campaign> updateCampaign(@PathVariable Long id, @RequestBody Campaign campaign) {
        return campaignService.updateCampaign(id, campaign);
    }

    @GetMapping("/campaigns/{id}/responses")
    public List<CampaignResponse> getCampaignResponses(@PathVariable Long id) {
        return campaignResponseService.getResponsesByCampaignId(id);
    }
}
