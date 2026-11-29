package com.antonionrodrigues.curriculo.profile;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Personal information and social links rendered across the site.
 * Values live in {@code application.yml} so content changes do not require a rebuild.
 */
@ConfigurationProperties(prefix = "site.profile")
public record SiteProfile(
        String firstName,
        String lastName,
        String fullName,
        String email,
        String mobile,
        String nationality,
        String birthDate,
        String gender,
        String bio,
        Social social) {

    public record Social(String linkedin, String facebook, String twitter, String github, String googlePlus) {
    }

    public String initials() {
        return (firstName == null ? "" : firstName.substring(0, 1))
                + (lastName == null ? "" : lastName.substring(0, 1));
    }
}
