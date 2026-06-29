import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Hotel_reservation {
    private static final String url = "jdbc:mysql://localhost:3306/hotel";
    private static final String username = "root";
    private static final String password = "1tq3grtd";
    public static void exit() throws InterruptedException{
        try {
            System.out.println("Exiting System ");
int i = 5;
while (i != 0) {
    System.out.print(".");
    Thread.sleep(450);
    i--; 
}
System.out.println();
System.out.println("--------THANK YOU FOR USING HOTEL MANAGEMENT RESERVATION SYSTEM!!!--------");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

}
    public static void main(String[] args) throws ClassNotFoundException, SQLException, InterruptedException{
       try {
        Class.forName("com.mysql.cj.jdbc.Driver");
       
       } catch (ClassNotFoundException e) {
        System.out.println(e.getMessage());
       }

       try {
        Connection con = DriverManager.getConnection(url,username,password);
        System.out.println("Connection successfull !! ");
         Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println();
            System.out.println("HOTEL MANAGEMENT SYSTEM ");
           
            System.out.println("1 . Reserve a room ");
            System.out.println("2 . View reservation ");
            System.out.println("3 . Get room number ");
            System.out.println("4 . Update reservation ");
            System.out.println("5 . Delete reservation ");
            System.out.println("0 . Exit");
            System.out.println("Choose a option ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    reserveRoom(con , sc);
                    break;
                case 2:
                    viewReservation(con);
                    break;
                case 3: 
                    getRoomNumber(con,sc);
                break;
                case 4:
                    updateReservation(con,sc);
                    break;
                case 5:
    deleteReservation(con, sc);
    break;

                case 0:
    con.close();
    sc.close();
    exit();
    return;
default:
    System.out.println("Invalid choice!!!");
    break;}}
       } catch (SQLException e) {
        System.out.println(e.getMessage());
        
       }
      
       
    }
     private static void reserveRoom(Connection con , Scanner sc){
        System.out.println("Enter guest name : ");
        String guestname = sc.next();
        sc.nextLine();
        System.out.println("Enter room number : ");
        int roomNumber = sc.nextInt();
        System.out.println("Enter conatact number : ");
        String contactNumber = sc.next();

    String query = "INSERT INTO reservation (guest_name, room_number, contact_number) VALUES ('"
        + guestname + "', "
        + roomNumber + ", '"
        + contactNumber + "')";

try (Statement stmt = con.createStatement()) {

    int affectedRows = stmt.executeUpdate(query);

    if (affectedRows > 0) {
        System.out.println("Reservation added successfully.");
    } else {
        System.out.println("Reservation failed.");
    }

} catch (Exception e) {
    e.printStackTrace();
}

       }
        private static void viewReservation(Connection con ) throws SQLException{
        String query = "SELECT reservation_id , guest_name , room_number , contact_number , reservation_date FROM reservation ;";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        try {
             while (rs.next()) {
        System.out.println("Reservation ID : " + rs.getInt("reservation_id"));
        System.out.println("Guest Name     : " + rs.getString("guest_name"));
        System.out.println("Room Number    : " + rs.getInt("room_number"));
        System.out.println("Contact Number : " + rs.getString("contact_number"));
        System.out.println("Reservation Date : " + rs.getTimestamp("reservation_date").toString());
        System.out.println("----------------------------");
    }

    rs.close();
    stmt.close();
        } catch (Exception e) {
           System.out.println(e.getMessage());
        }
       }
       private static void getRoomNumber(Connection con , Scanner sc ){
        try{
            System.out.println("Enter reservation number : ");
            int reservationid = sc.nextInt();
            System.out.println("Enter guest name : ");
            String guestname = sc.next();
           String query = "SELECT room_number FROM reservation " +
             "WHERE reservation_id = " + reservationid +
             " AND guest_name = '" + guestname + "'";

            try{
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(query);
                if(rs.next()){
                    int roomNumber = rs.getInt("room_number");
                    System.out.println("Room number for Reservation id " + reservationid + " and guest name " + guestname + " is " + roomNumber);
                }
                else{
                    System.out.println("Reservation id not found !!");
                }
                rs.close();
                stmt.close();
          
        } catch(Exception e){
                System.out.println(e.getMessage());
            }
            
        }
        catch(Exception e ){
            System.out.println(e.getMessage());
        }
       }
       private static boolean reservationExists(Connection con, int reservationid) {
    try {
        String query = "SELECT reservation_id FROM reservation WHERE reservation_id = " + reservationid;

        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
        return false;  
    }
}
       private static void updateReservation(Connection con , Scanner sc){
        try {
            System.out.println("Enter reservation Id to Update : ");
            int reservationid = sc.nextInt();
            sc.nextLine();
            if(!reservationExists(con,reservationid)){
                System.out.println("reservation not found for the given id ");
                return;

            }
            System.out.println("Enter new guest name : ");
            String newGuestName = sc.next();
            System.out.println("Enter new room number : ");
            int newRoomNumber = sc.nextInt();
            System.out.println("enter new contact number : ");
            String newContactNumber = sc.next();
            String query = "UPDATE reservation SET guest_name = '" + newGuestName + "', " +
             "room_number = " + newRoomNumber + ", " +
             "contact_number = '" + newContactNumber + "' " +
             "WHERE reservation_id = " + reservationid;

             try {
                Statement stmt = con.createStatement();
               int affectedRows = stmt.executeUpdate(query);
               if(affectedRows>0){
                System.out.println("Reservation update sucesfully !!! ");

               }
               else{
                System.out.println("update fail ");
               }
             } catch (Exception e) {
                e.printStackTrace();
             }
            } catch (Exception e) {
               e.printStackTrace();
        }
       }
       private static void deleteReservation(Connection con , Scanner sc ){
        try {
            System.out.println("Enter reservation id to delete : ");
            int reservationid = sc.nextInt();
            if(!reservationExists(con, reservationid)){
                System.out.println("reservation not found enter valid id ");
                return;
                
            }

       
        String qurey = "DELETE FROM reservation WHERE reservation_id = " + reservationid;
        try {
            Statement stmt = con.createStatement();
            int affectedRows = stmt.executeUpdate(qurey);
            if(affectedRows> 0){
                 System.out.println("reservation deleted sucessfully");
            }
            else{
                System.out.println("Deletion Failed ");
            }
               
            

        } catch (Exception e) {
            e.printStackTrace();
        }
       }
       catch(Exception e){
        e.getMessage();
       }
      
}

}
