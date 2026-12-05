package edu.pitt.se;

public class PhysicianNotesStrategy implements DataProcessingStrategy {

    // Strips filler words "uhm" and "basically".
    // Expands "pt" and "bp" abbreviations.
    // Adds [NOTES] prefix.

    @Override
    public String process(String text) {

        String result = text;

        result = result.replace(" uhm", "");
        result = result.replace(" basically", "");

        result = result.replace("pt", "patient");
        result = result.replace("bp", "blood pressure");

        return "[NOTES] " + result;

    }
    
}