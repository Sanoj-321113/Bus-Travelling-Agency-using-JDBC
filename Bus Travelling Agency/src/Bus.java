



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Bus {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/bus_agency";
    private static final String username = "root";
    private static final String password = "sanoj";

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*============================================================================
        Driver Connection
        =============================================================================*/

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        /*============================================================================
        Database Connection
        =============================================================================*/

        try {

            Connection connection =
                    DriverManager.getConnection(url, username, password);

            while (true) {

                System.out.println("\n======================================");
                System.out.println("       BUS TRAVELLING AGENCY");
                System.out.println("======================================");
                System.out.println("1. Add Bus");
                System.out.println("2. View Buses");
                System.out.println("3. Search Bus");
                System.out.println("4. Update Bus");
                System.out.println("5. Delete Bus");
                System.out.println("6. Book Ticket");
                System.out.println("7. View Bookings");
                System.out.println("8. Search Booking");
                System.out.println("9. Update Booking");
                System.out.println("10. Cancel Booking");
                System.out.println("11. Exit");
                System.out.println("======================================");

                System.out.print("Enter Choice: ");
                int choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        addBus(connection, scanner);
                        break;

                    case 2:
                        viewBuses(connection);
                        break;

                    case 3:
                        searchBus(connection, scanner);
                        break;

                    case 4:
                        updateBus(connection, scanner);
                        break;

                    case 5:
                        deleteBus(connection, scanner);
                        break;

                    case 6:
                        bookTicket(connection, scanner);
                        break;

                    case 7:
                        viewBookings(connection);
                        break;

                    case 8:
                        searchBooking(connection, scanner);
                        break;

                    case 9:
                        updateBooking(connection, scanner);
                        break;

                    case 10:
                        cancelBooking(connection, scanner);
                        break;

                    case 11:
                        connection.close();
                        scanner.close();
                        System.out.println("Thank You!");
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Add Bus
    =============================================================================*/

    static void addBus(Connection connection, Scanner scanner) {

        String query =
                "INSERT INTO buses " +
                        "(bus_number, driver_name, source, destination, total_seats, fare) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            System.out.print("Enter Bus Number: ");
            String bus_number = scanner.next();

            System.out.print("Enter Driver Name: ");
            String driver_name = scanner.next();

            System.out.print("Enter Source: ");
            String source = scanner.next();

            System.out.print("Enter Destination: ");
            String destination = scanner.next();

            System.out.print("Enter Total Seats: ");
            int total_seats = scanner.nextInt();

            System.out.print("Enter Fare: ");
            double fare = scanner.nextDouble();

            preparedStatement.setString(1, bus_number);
            preparedStatement.setString(2, driver_name);
            preparedStatement.setString(3, source);
            preparedStatement.setString(4, destination);
            preparedStatement.setInt(5, total_seats);
            preparedStatement.setDouble(6, fare);

            int rowAffected = preparedStatement.executeUpdate();

            if (rowAffected > 0) {
                System.out.println("Bus Added Successfully!");
            } else {
                System.out.println("Bus Adding Failed!");
            }

            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    View Buses
    =============================================================================*/

    static void viewBuses(Connection connection) {

        String query = "SELECT * FROM buses";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            System.out.println("\n==========================================================");
            System.out.println("                    ALL BUSES");
            System.out.println("==========================================================");

            while (resultSet.next()) {

                System.out.println("Bus ID        : "
                        + resultSet.getInt("bus_id"));

                System.out.println("Bus Number    : "
                        + resultSet.getString("bus_number"));

                System.out.println("Driver Name   : "
                        + resultSet.getString("driver_name"));

                System.out.println("Source        : "
                        + resultSet.getString("source"));

                System.out.println("Destination   : "
                        + resultSet.getString("destination"));

                System.out.println("Available Seat: "
                        + resultSet.getInt("total_seats"));

                System.out.println("Fare          : "
                        + resultSet.getDouble("fare"));

                System.out.println("----------------------------------------------------------");
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Search Bus
    =============================================================================*/

    static void searchBus(Connection connection, Scanner scanner) {

        String query =
                "SELECT * FROM buses WHERE bus_id = ?";

        try {

            System.out.print("Enter Bus ID: ");
            int bus_id = scanner.nextInt();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setInt(1, bus_id);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                System.out.println("\nBus Found!");

                System.out.println("Bus ID        : "
                        + resultSet.getInt("bus_id"));

                System.out.println("Bus Number    : "
                        + resultSet.getString("bus_number"));

                System.out.println("Driver Name   : "
                        + resultSet.getString("driver_name"));

                System.out.println("Source        : "
                        + resultSet.getString("source"));

                System.out.println("Destination   : "
                        + resultSet.getString("destination"));

                System.out.println("Available Seat: "
                        + resultSet.getInt("total_seats"));

                System.out.println("Fare          : "
                        + resultSet.getDouble("fare"));

            } else {

                System.out.println("Bus Not Found!");

            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Update Bus
    =============================================================================*/

    static void updateBus(Connection connection, Scanner scanner) {

        String query =
                "UPDATE buses SET bus_number = ?, driver_name = ?, " +
                        "source = ?, destination = ?, total_seats = ?, fare = ? " +
                        "WHERE bus_id = ?";

        try {

            System.out.print("Enter Bus ID: ");
            int bus_id = scanner.nextInt();

            System.out.print("Enter New Bus Number: ");
            String bus_number = scanner.next();

            System.out.print("Enter New Driver Name: ");
            String driver_name = scanner.next();

            System.out.print("Enter New Source: ");
            String source = scanner.next();

            System.out.print("Enter New Destination: ");
            String destination = scanner.next();

            System.out.print("Enter New Total Seats: ");
            int total_seats = scanner.nextInt();

            System.out.print("Enter New Fare: ");
            double fare = scanner.nextDouble();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, bus_number);
            preparedStatement.setString(2, driver_name);
            preparedStatement.setString(3, source);
            preparedStatement.setString(4, destination);
            preparedStatement.setInt(5, total_seats);
            preparedStatement.setDouble(6, fare);
            preparedStatement.setInt(7, bus_id);

            int rowAffected =
                    preparedStatement.executeUpdate();

            if (rowAffected > 0) {
                System.out.println("Bus Updated Successfully!");
            } else {
                System.out.println("Bus Not Found!");
            }

            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Delete Bus
    =============================================================================*/

    static void deleteBus(Connection connection, Scanner scanner) {

        String query =
                "DELETE FROM buses WHERE bus_id = ?";

        try {

            System.out.print("Enter Bus ID: ");
            int bus_id = scanner.nextInt();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setInt(1, bus_id);

            int rowAffected =
                    preparedStatement.executeUpdate();

            if (rowAffected > 0) {
                System.out.println("Bus Deleted Successfully!");
            } else {
                System.out.println("Bus Not Found!");
            }

            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Book Ticket
    =============================================================================*/

    static void bookTicket(Connection connection, Scanner scanner) {

        try {

            connection.setAutoCommit(false);

            System.out.print("Enter Bus ID: ");
            int bus_id = scanner.nextInt();

            /*--------------------------------------------------------------------
            Check Bus
            --------------------------------------------------------------------*/

            String busQuery =
                    "SELECT total_seats, fare FROM buses WHERE bus_id = ?";

            PreparedStatement busStatement =
                    connection.prepareStatement(busQuery);

            busStatement.setInt(1, bus_id);

            ResultSet resultSet =
                    busStatement.executeQuery();

            if (!resultSet.next()) {

                System.out.println("Bus Not Found!");

                connection.rollback();
                busStatement.close();
                return;
            }

            int availableSeats =
                    resultSet.getInt("total_seats");

            double fare =
                    resultSet.getDouble("fare");

            resultSet.close();
            busStatement.close();


            /*--------------------------------------------------------------------
            Passenger Details
            --------------------------------------------------------------------*/

            System.out.print("Enter Passenger Name: ");
            String passenger_name = scanner.next();

            System.out.print("Enter Passenger Age: ");
            int passenger_age = scanner.nextInt();

            System.out.print("Enter Passenger Phone: ");
            String passenger_phone = scanner.next();

            System.out.print("Enter Seats: ");
            int seats_booked = scanner.nextInt();


            /*--------------------------------------------------------------------
            Check Available Seats
            --------------------------------------------------------------------*/

            if (seats_booked <= 0) {

                System.out.println("Seats must be greater than 0!");

                connection.rollback();
                return;
            }

            if (seats_booked > availableSeats) {

                System.out.println("Not Enough Seats Available!");

                connection.rollback();
                return;
            }


            /*--------------------------------------------------------------------
            Calculate Total Fare
            --------------------------------------------------------------------*/

            double total_fare =
                    fare * seats_booked;

            System.out.println("Total Fare: " + total_fare);


            /*--------------------------------------------------------------------
            Insert Booking
            --------------------------------------------------------------------*/

            String bookingQuery =
                    "INSERT INTO bookings " +
                            "(bus_id, passenger_name, passenger_age, " +
                            "passenger_phone, seats_booked, total_fare) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement bookingStatement =
                    connection.prepareStatement(bookingQuery);

            bookingStatement.setInt(1, bus_id);
            bookingStatement.setString(2, passenger_name);
            bookingStatement.setInt(3, passenger_age);
            bookingStatement.setString(4, passenger_phone);
            bookingStatement.setInt(5, seats_booked);
            bookingStatement.setDouble(6, total_fare);

            int bookingRow =
                    bookingStatement.executeUpdate();


            /*--------------------------------------------------------------------
            Update Available Seats
            --------------------------------------------------------------------*/

            String updateSeatQuery =
                    "UPDATE buses SET total_seats = total_seats - ? " +
                            "WHERE bus_id = ?";

            PreparedStatement seatStatement =
                    connection.prepareStatement(updateSeatQuery);

            seatStatement.setInt(1, seats_booked);
            seatStatement.setInt(2, bus_id);

            int seatRow =
                    seatStatement.executeUpdate();


            /*--------------------------------------------------------------------
            Commit Transaction
            --------------------------------------------------------------------*/

            if (bookingRow > 0 && seatRow > 0) {

                connection.commit();

                System.out.println("=================================");
                System.out.println("Ticket Booked Successfully!");
                System.out.println("Total Fare: " + total_fare);
                System.out.println("=================================");

            } else {

                connection.rollback();

                System.out.println("Booking Failed!");

            }

            bookingStatement.close();
            seatStatement.close();

            connection.setAutoCommit(true);

        } catch (SQLException e) {

            try {
                connection.rollback();
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    View Bookings
    =============================================================================*/

    static void viewBookings(Connection connection) {

        String query =
                "SELECT b.booking_id, b.bus_id, bs.bus_number, " +
                        "b.passenger_name, b.passenger_age, " +
                        "b.passenger_phone, b.seats_booked, b.total_fare " +
                        "FROM bookings b " +
                        "JOIN buses bs ON b.bus_id = bs.bus_id";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            System.out.println("\n============================================================");
            System.out.println("                     ALL BOOKINGS");
            System.out.println("============================================================");

            while (resultSet.next()) {

                System.out.println("Booking ID     : "
                        + resultSet.getInt("booking_id"));

                System.out.println("Bus ID         : "
                        + resultSet.getInt("bus_id"));

                System.out.println("Bus Number     : "
                        + resultSet.getString("bus_number"));

                System.out.println("Passenger Name : "
                        + resultSet.getString("passenger_name"));

                System.out.println("Passenger Age  : "
                        + resultSet.getInt("passenger_age"));

                System.out.println("Phone Number   : "
                        + resultSet.getString("passenger_phone"));

                System.out.println("Seats Booked   : "
                        + resultSet.getInt("seats_booked"));

                System.out.println("Total Fare     : "
                        + resultSet.getDouble("total_fare"));

                System.out.println("------------------------------------------------------------");
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Search Booking
    =============================================================================*/

    static void searchBooking(Connection connection, Scanner scanner) {

        String query =
                "SELECT b.booking_id, b.bus_id, bs.bus_number, " +
                        "b.passenger_name, b.passenger_age, " +
                        "b.passenger_phone, b.seats_booked, b.total_fare " +
                        "FROM bookings b " +
                        "JOIN buses bs ON b.bus_id = bs.bus_id " +
                        "WHERE b.booking_id = ?";

        try {

            System.out.print("Enter Booking ID: ");
            int booking_id = scanner.nextInt();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setInt(1, booking_id);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                System.out.println("\nBooking Found!");

                System.out.println("Booking ID     : "
                        + resultSet.getInt("booking_id"));

                System.out.println("Bus ID         : "
                        + resultSet.getInt("bus_id"));

                System.out.println("Bus Number     : "
                        + resultSet.getString("bus_number"));

                System.out.println("Passenger Name : "
                        + resultSet.getString("passenger_name"));

                System.out.println("Passenger Age  : "
                        + resultSet.getInt("passenger_age"));

                System.out.println("Phone Number   : "
                        + resultSet.getString("passenger_phone"));

                System.out.println("Seats Booked   : "
                        + resultSet.getInt("seats_booked"));

                System.out.println("Total Fare     : "
                        + resultSet.getDouble("total_fare"));

            } else {

                System.out.println("Booking Not Found!");

            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Update Booking
    =============================================================================*/

    static void updateBooking(Connection connection, Scanner scanner) {

        String query =
                "UPDATE bookings SET passenger_name = ?, " +
                        "passenger_age = ?, passenger_phone = ?, " +
                        "seats_booked = ?, total_fare = ? " +
                        "WHERE booking_id = ?";

        try {

            System.out.print("Enter Booking ID: ");
            int booking_id = scanner.nextInt();

            System.out.print("Enter New Passenger Name: ");
            String passenger_name = scanner.next();

            System.out.print("Enter New Age: ");
            int passenger_age = scanner.nextInt();

            System.out.print("Enter New Phone Number: ");
            String passenger_phone = scanner.next();

            System.out.print("Enter New Seats: ");
            int seats_booked = scanner.nextInt();

            System.out.print("Enter New Total Fare: ");
            double total_fare = scanner.nextDouble();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, passenger_name);
            preparedStatement.setInt(2, passenger_age);
            preparedStatement.setString(3, passenger_phone);
            preparedStatement.setInt(4, seats_booked);
            preparedStatement.setDouble(5, total_fare);
            preparedStatement.setInt(6, booking_id);

            int rowAffected =
                    preparedStatement.executeUpdate();

            if (rowAffected > 0) {
                System.out.println("Booking Updated Successfully!");
            } else {
                System.out.println("Booking Not Found!");
            }

            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /*============================================================================
    Cancel Booking
    =============================================================================*/

    static void cancelBooking(Connection connection, Scanner scanner) {

        try {

            connection.setAutoCommit(false);

            System.out.print("Enter Booking ID: ");
            int booking_id = scanner.nextInt();


            /*--------------------------------------------------------------------
            Get Booking Details
            --------------------------------------------------------------------*/

            String selectQuery =
                    "SELECT bus_id, seats_booked " +
                            "FROM bookings WHERE booking_id = ?";

            PreparedStatement selectStatement =
                    connection.prepareStatement(selectQuery);

            selectStatement.setInt(1, booking_id);

            ResultSet resultSet =
                    selectStatement.executeQuery();

            if (!resultSet.next()) {

                System.out.println("Booking Not Found!");

                connection.rollback();
                selectStatement.close();
                return;
            }

            int bus_id =
                    resultSet.getInt("bus_id");

            int seats_booked =
                    resultSet.getInt("seats_booked");

            resultSet.close();
            selectStatement.close();


            /*--------------------------------------------------------------------
            Return Seats to Bus
            --------------------------------------------------------------------*/

            String updateBusQuery =
                    "UPDATE buses SET total_seats = total_seats + ? " +
                            "WHERE bus_id = ?";

            PreparedStatement updateBusStatement =
                    connection.prepareStatement(updateBusQuery);

            updateBusStatement.setInt(1, seats_booked);
            updateBusStatement.setInt(2, bus_id);

            int busRow =
                    updateBusStatement.executeUpdate();


            /*--------------------------------------------------------------------
            Delete Booking
            --------------------------------------------------------------------*/

            String deleteQuery =
                    "DELETE FROM bookings WHERE booking_id = ?";

            PreparedStatement deleteStatement =
                    connection.prepareStatement(deleteQuery);

            deleteStatement.setInt(1, booking_id);

            int bookingRow =
                    deleteStatement.executeUpdate();


            /*--------------------------------------------------------------------
            Commit
            --------------------------------------------------------------------*/

            if (busRow > 0 && bookingRow > 0) {

                connection.commit();

                System.out.println("Booking Cancelled Successfully!");

            } else {

                connection.rollback();

                System.out.println("Booking Cancellation Failed!");

            }

            updateBusStatement.close();
            deleteStatement.close();

            connection.setAutoCommit(true);

        } catch (SQLException e) {

            try {
                connection.rollback();
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println(e.getMessage());
        }
    }
}