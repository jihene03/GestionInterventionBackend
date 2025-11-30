package com.dev.tn.dto;

import java.time.LocalDateTime;

public class InterventionDTO {
    private LocalDateTime plannedAt;

    public LocalDateTime getPlannedAt() {
        return plannedAt;
    }

    public void setPlannedAt(LocalDateTime plannedAt) {
        this.plannedAt = plannedAt;
    }
}
