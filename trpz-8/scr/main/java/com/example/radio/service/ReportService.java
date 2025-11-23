package com.example.radio.service;

import com.example.radio.model.TrackElement;
import com.example.radio.service.report.JsonExportVisitor;
import com.example.radio.service.report.ReportVisitor;
import com.example.radio.service.report.XmlExportVisitor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final List<TrackElement> tracks;

    public String generateReport(String format) {
        ReportVisitor visitor;
        if ("xml".equalsIgnoreCase(format)) {
            visitor = new XmlExportVisitor();
        } else {
            visitor = new JsonExportVisitor();
        }

        for (TrackElement track : tracks) {
            track.accept(visitor);
        }
        return visitor.getReport();
    }
}