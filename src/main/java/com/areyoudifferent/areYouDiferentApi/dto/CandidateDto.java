package com.areyoudifferent.areYouDiferentApi.dto;

import java.util.List;

public record CandidateDto(List<Candidate> candidates) {

    public record Candidate(Content content) {}

    public record Content(List<Part> parts) {}

    public record Part(String text) {}
    
}
