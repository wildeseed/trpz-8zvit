package com.example.radio.model;

import com.example.radio.service.report.ReportVisitor;

public interface TrackElement {
    void accept(ReportVisitor visitor);
}