
package Chatbot;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateTimeService {

    // Current Time
    public String getCurrentTime() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("hh:mm:ss a");

        return LocalTime.now().format(formatter);

    }

    // Current Date
    public String getCurrentDate() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        return LocalDate.now().format(formatter);

    }

    // Current Day
    public String getCurrentDay() {

        DayOfWeek day = LocalDate.now().getDayOfWeek();

        return switch (day) {

            case MONDAY -> "Monday";

            case TUESDAY -> "Tuesday";

            case WEDNESDAY -> "Wednesday";

            case THURSDAY -> "Thursday";

            case FRIDAY -> "Friday";

            case SATURDAY -> "Saturday";

            case SUNDAY -> "Sunday";

        };

    }

    // Date & Time
    public String getCurrentDateTime() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy hh:mm:ss a");

        return LocalDateTime.now().format(formatter);

    }

    // Greeting
    public String getGreeting() {

        int hour = LocalTime.now().getHour();

        if (hour >= 5 && hour < 12) {

            return "Good Morning ☀️";

        }

        if (hour >= 12 && hour < 17) {

            return "Good Afternoon 🌤";

        }

        if (hour >= 17 && hour < 21) {

            return "Good Evening 🌇";

        }

        return "Good Night 🌙";

    }

    // Month
    public String getMonth() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM");

        return LocalDate.now().format(formatter);

    }

    // Year
    public int getYear() {

        return LocalDate.now().getYear();

    }

    // Weekend?
    public boolean isWeekend() {

        DayOfWeek day = LocalDate.now().getDayOfWeek();

        return day == DayOfWeek.SATURDAY ||
                day == DayOfWeek.SUNDAY;

    }

    // Full Information
    public String getFullDateTimeInfo() {

        StringBuilder builder = new StringBuilder();

        builder.append("📅 Date : ")
                .append(getCurrentDate())
                .append("\n");

        builder.append("🕒 Time : ")
                .append(getCurrentTime())
                .append("\n");

        builder.append("📆 Day : ")
                .append(getCurrentDay())
                .append("\n");

        builder.append("👋 ")
                .append(getGreeting());

        return builder.toString();

    }

}