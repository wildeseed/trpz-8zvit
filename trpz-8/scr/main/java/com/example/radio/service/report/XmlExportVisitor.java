package com.example.radio.service.report;

import com.example.radio.model.PodcastTrack;
import com.example.radio.model.SongTrack;
import org.springframework.stereotype.Component;

@Component("xmlVisitor")
public class XmlExportVisitor implements ReportVisitor {

    private final StringBuilder xmlBuilder = new StringBuilder("<playlist>");

    @Override
    public void visitSong(SongTrack song) {
        xmlBuilder.append("<song>")
                  .append("<title>").append(song.getTitle()).append("</title>")
                  .append("<artist>").append(song.getArtist()).append("</artist>")
                  .append("</song>");
    }

    @Override
    public void visitPodcast(PodcastTrack podcast) {
        xmlBuilder.append("<podcast>")
                  .append("<host>").append(podcast.getHost()).append("</host>")
                  .append("<topic>").append(podcast.getTopic()).append("</topic>")
                  .append("</podcast>");
    }

    @Override
    public String getReport() {
        xmlBuilder.append("</playlist>");
        return xmlBuilder.toString();
    }
}