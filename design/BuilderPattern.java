
package design;

import java.util.Scanner;

public class BuilderPattern {

    static class Booking {

        private String customerName;
        private String roomType;
        private boolean breakfast;

        private Booking(Builder builder) {
            this.customerName = builder.customerName;
            this.roomType = builder.roomType;
            this.breakfast = builder.breakfast;
        }

        void display() {
            System.out.println("Customer Name: " + customerName);
            System.out.println("Room Type: " + roomType);
            System.out.println("Breakfast: " + breakfast);
        }

        static class Builder {

            private String customerName;
            private String roomType;
            private boolean breakfast;

            Builder setCustomerName(String name) {
                this.customerName = name;
                return this;
            }

            Builder setRoomType(String room) {
                this.roomType = room;
                return this;
            }

            Builder setBreakfast(boolean breakfast) {
                this.breakfast = breakfast;
                return this;
            }

            Booking build() {
                return new Booking(this);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter room type: ");
        String room = sc.nextLine();

        System.out.print("Breakfast required? (true/false): ");
        boolean breakfast = sc.nextBoolean();

        Booking booking = new Booking.Builder()
                .setCustomerName(name)
                .setRoomType(room)
                .setBreakfast(breakfast)
                .build();

        System.out.println("\nBooking Details:");
        booking.display();

        sc.close();
    }
}
