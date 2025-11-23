package com.example.radio.model;

import com.example.radio.service.report.ReportVisitor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SongTrack implements TrackElement {
    private String title;
    private String artist;
    private String album;

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitSong(this);
    }
}