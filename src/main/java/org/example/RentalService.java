package org.example;

public class RentalService {

    private List<Classroom> classrooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
    }

    public void viewClassrooms() {
        classrooms.forEach(System.out::println);
    }

    public boolean rentClassroom(int classroomId, String date, String timeSlot, String renterName) {
        for (Booking booking : bookings) {
            if (booking.getClassroom().getId() == classroomId &&
                    booking.getDate().equals(date) &&
                    booking.getTimeSlot().equals(timeSlot)) {
                return false; // already booked
            }
        }

        Classroom classroom = findClassroomById(classroomId);
        if (classroom == null) return false;

        bookings.add(new Booking(classroom, date, timeSlot, renterName));
        return true;
    }

    public void viewBookings() {
        bookings.forEach(System.out::println);
    }

    private Classroom findClassroomById(int id) {
        for (Classroom classroom : classrooms) {
            if (classroom.getId() == id) {
                return classroom;
            }
        }
        return null;
    }
}
