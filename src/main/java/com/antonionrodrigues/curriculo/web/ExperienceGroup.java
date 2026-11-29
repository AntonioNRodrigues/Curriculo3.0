package com.antonionrodrigues.curriculo.web;

import com.antonionrodrigues.curriculo.curriculum.ExperienceView;

import java.util.List;

public record ExperienceGroup(String key, String label, List<ExperienceView> items) {
}
