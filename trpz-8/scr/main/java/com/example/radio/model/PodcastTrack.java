package com.example.radio.model;

import com.example.radio.service.report.ReportVisitor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PodcastTrack implements TrackElement {
    private String topic;
    private String host;
    private int durationMinutes;

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitPodcast(this);
    }
}