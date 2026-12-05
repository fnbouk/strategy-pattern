package edu.pitt.se;

public class PatientDataStrategy implements DataProcessingStrategy {

    // Rejects records missing a name or condition.
    // Masks name with asterisks and adds [PATIENT] prefix.

    @Override
    public String process(String text) {

        String result = text;

        if (!result.contains("Name") || !result.contains("Condition"))
            return "Invalid patient record.";

        result = result.replaceAll("Name: [A-Za-z ]+", "Name: *****");
        return "[PATIENT] " + result;

    }

}