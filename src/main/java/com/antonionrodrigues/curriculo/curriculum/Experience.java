package com.antonionrodrigues.curriculo.curriculum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

@Entity
@Table(name = "experience")
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ExperienceCategory category;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(nullable = false, length = 200)
    private String job;

    @Column(nullable = false, length = 2000)
    private String activities;

    @Column(nullable = false, length = 300)
    private String place;

    @Column(length = 100)
    private String note;

    protected Experience() {
    }

    public Experience(ExperienceCategory category, LocalDate startDate, LocalDate endDate,
                      String job, String activities, String place, String note) {
        this.category = category;
        this.startDate = startDate;
        this.endDate = endDate;
        this.job = job;
        this.activities = activities;
        this.place = place;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public ExperienceCategory getCategory() {
        return category;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getJob() {
        return job;
    }

    public String getActivities() {
        return activities;
    }

    public String getPlace() {
        return place;
    }

    public String getNote() {
        return note;
    }

    public long durationInMonths() {
        LocalDate end = endDate != null ? endDate : LocalDate.now();
        return ChronoUnit.MONTHS.between(startDate, end);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Experience experience)) {
            return false;
        }
        return id != null && Objects.equals(id, experience.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
