package com.example.radio.service.report;

import com.example.radio.model.PodcastTrack;
import com.example.radio.model.SongTrack;

public interface ReportVisitor {
    void visitSong(SongTrack song);
    void visitPodcast(PodcastTrack podcast);
    String getReport();
}