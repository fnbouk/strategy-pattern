package edu.pitt.se;

public class AppointmentScheduleStrategy implements DataProcessingStrategy {

    // Converts 9am, 10am, 2pm and 3pm to 24hr.
    // Adds [SCHEDULE] prefix.

    @Override
    public String process(String text) {

        String result = text;

        result = result.replace("9am", "09:00");
        result = result.replace("10am", "10:00");
        result = result.replace("2pm", "14:00");
        result = result.replace("3pm", "15:00");

        return "[SCHEDULE] " + result;

    }

}