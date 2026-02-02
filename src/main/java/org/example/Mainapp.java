package org.example;

public class Mainapp {public static void main(String[] args) {
    RentalService service = new RentalService();
    Scanner scanner = new Scanner(System.in);

    service.addClassroom(new Classroom(1, "Room A", 40));
    service.addClassroom(new Classroom(2, "Room B", 60));

    while (true) {
        System.out.println("\nClassroom Rental System");
        System.out.println("1. View Classrooms");
        System.out.println("2. Rent Classroom");
        System.out.println("3. View Bookings");
        System.out.println("4. Exit");
        System.out.print("Choose: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                service.viewClassrooms();
                break;

            case 2:
                System.out.print("Classroom ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Date (YYYY-MM-DD): ");
                String date = scanner.nextLine();

                System.out.print("Time Slot (e.g. 10-12): ");
                String time = scanner.nextLine();

                System.out.print("Renter Name: ");
                String name = scanner.nextLine();

                boolean success = service.rentClassroom(id, date, time, name);
                System.out.println(success ? "Booking successful!" : "Booking failed!");
                break;

            case 3:
                service.viewBookings();
                break;

            case 4:
                System.exit(0);
        }
    }
}
}
}
