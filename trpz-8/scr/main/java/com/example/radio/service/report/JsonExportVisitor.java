package com.example.radio.service.report;

import com.example.radio.model.PodcastTrack;
import com.example.radio.model.SongTrack;
import org.springframework.stereotype.Component;

@Component("jsonVisitor")
public class JsonExportVisitor implements ReportVisitor {

    private final StringBuilder jsonBuilder = new StringBuilder("[");

    @Override
    public void visitSong(SongTrack song) {
        String entry = String.format(
            "{\"type\":\"song\", \"title\":\"%s\", \"artist\":\"%s\"},",
            song.getTitle(), song.getArtist()
        );
        jsonBuilder.append(entry);
    }

    @Override
    public void visitPodcast(PodcastTrack podcast) {
        String entry = String.format(
            "{\"type\":\"podcast\", \"host\":\"%s\", \"topic\":\"%s\"},",
            podcast.getHost(), podcast.getTopic()
        );
        jsonBuilder.append(entry);
    }

    @Override
    public String getReport() {
        if (jsonBuilder.length() > 1) {
            jsonBuilder.setLength(jsonBuilder.length() - 1);
        }
        jsonBuilder.append("]");
        return jsonBuilder.toString();
    }
}