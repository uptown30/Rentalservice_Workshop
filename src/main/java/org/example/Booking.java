package org.example;

public class Booking {
    private Classroom classroom;
    private String date;
    private String timeSlot;
    private String renterName;

    public Booking(Classroom classroom, String date, String timeSlot, String renterName) {
        this.classroom = classroom;
        this.date = date;
        this.timeSlot = timeSlot;
        this.renterName = renterName;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public String getDate() {
        return date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    @Override
    public String toString() {
        return "Classroom: " + classroom.getName() +
                ", Date: " + date +
                ", Time: " + timeSlot +
                ", Rented By: " + renterName;
    }
}
}
