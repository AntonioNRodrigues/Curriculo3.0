package com.antonionrodrigues.curriculo.web;

import com.antonionrodrigues.curriculo.profile.SiteProfile;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.time.Year;

@ControllerAdvice
public class GlobalModelAdvice {

    private final SiteProfile profile;

    public GlobalModelAdvice(SiteProfile profile) {
        this.profile = profile;
    }

    @ModelAttribute("profile")
    public SiteProfile profile() {
        return profile;
    }

    @ModelAttribute("currentYear")
    public int currentYear() {
        return Year.now().getValue();
    }
}
