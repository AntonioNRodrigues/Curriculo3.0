package com.antonionrodrigues.curriculo.web;

import com.antonionrodrigues.curriculo.curriculum.EducationView;

import java.util.List;

public record EducationGroup(String key, String label, List<EducationView> items) {
}
