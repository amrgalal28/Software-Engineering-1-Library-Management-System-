import java.io.FileWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.JOptionPane;


public class Roombookingcontrol {
    String connectionURL= "jdbc:derby://localhost:1527/Library";
    String username = "G15";
    String password = "G15";
    public boolean checkavailablility(Room room){
        if(room.availability){
            return true;
        }
        else{
            return false;
        }
    }
   
    public boolean checkdate(String sdate , String edate){
        int startdate = Integer.parseInt(sdate);
        int enddate = Integer.parseInt(edate);
        if(startdate < enddate){
            return true;
        }
        else {
            return false;
        }
    }
    
    public Room getroom(int id){
        for(Room room : Room.rooms){
            if(room.getRoomID() == id){
                return room;
            }
        }
        return null;
    }
    
     public boolean checkStudentID(int id){
        for(int i = 0 ; i<(Student.students.size()-1);i++){
            if(Student.students.get(i).getID() == id){
                return true;
            }
        }
        return false;
     }
     
     public void bookRoom(Student student, Room bookedRoom, String startDate, String endDate, int capacity) {
    boolean isValidStudent = checkStudentID(student.getID());
    boolean areDatesValid = checkdate(startDate, endDate);
    boolean isRoomAvailable = checkavailablility(bookedRoom);
    
    try{
        if (isValidStudent && areDatesValid && isRoomAvailable) {
            Connection conn = DriverManager.getConnection(connectionURL, username, password);
            Statement st = conn.createStatement();
            String sql = "INSERT INTO Roombooking (RoomID, Student_ID,sdate,edate , capacity) VALUES ("+bookedRoom.getRoomID()+","+student.getID()+","+startDate+","+endDate+","+capacity+");";
            String sq2 = "UPDATE Student SET Roombooked="+(bookedRoom.getRoomID())+" WHERE ID="+student.getID()+";";
            st.executeUpdate(sql);
            st.executeUpdate(sq2);
            st.close(); conn.close();
             JOptionPane.showMessageDialog(null, "database updated.");
        }
    }
    catch(Exception e){
        JOptionPane.showMessageDialog(null, "connection failed.");
    
    if (isValidStudent && areDatesValid && isRoomAvailable) {
        new Roombooking(student, bookedRoom, startDate, endDate, capacity);
        student.setRoombooked(bookedRoom);
        bookedRoom.setAvailability(false);
        try{
                    FileWriter myWriter = new FileWriter ("Roomreservations.text",true);
                    myWriter .write(""+bookedRoom.getRoomID()+","+student.getFullname());
                    myWriter .write(System.getProperty("line.separator"));
                    myWriter .write(""+"//"+student.getID()+","+student.getEmail()+","+bookedRoom.getCapacity()+"//");
                    myWriter .write(System.getProperty("line.separator"));
                    myWriter .write("---------------------------------------------");
                    myWriter .write(System.getProperty("line.separator"));
                    myWriter .close();
                    JOptionPane.showMessageDialog(null,"the data is writren in the text file");
                }
                catch(Exception e2){
                JOptionPane.showMessageDialog(null,"error occured while writing in the text file");
                }
        JOptionPane.showMessageDialog(null,"the booking has made successfully.");
    } 
    else {
        // Handle the case when booking cannot be made
        JOptionPane.showMessageDialog(null,"Booking failed. Please check Data");
    }
     }
     }
    public void Returnbooking(Student student, Room bookedRoom){
        try{
           Connection conn = DriverManager.getConnection(connectionURL, username, password);
            Statement st = conn.createStatement();
           String sq1 = "UPDATE Room SET availability="+(true)+" WHERE ID="+bookedRoom.getRoomID()+";";
            String sq2 = "UPDATE Student SET RoombookedID="+(null)+" WHERE ID="+student.getID()+";";
            st.executeUpdate(sq1);
            st.executeUpdate(sq2);
            st.close(); conn.close();
            JOptionPane.showMessageDialog(null,"Data inserted into the database");
        }
        catch(Exception e){
             JOptionPane.showMessageDialog(null,"connection failed");
        
        
        
       try{
            int roomid = bookedRoom.getRoomID();
            int studentid = student.getID();
            for(Roombooking booking : Roombooking.Roomlist){
                if(booking.getBookedroom().getRoomID() == roomid && booking.getOwner().getID() == studentid){
                booking.getBookedroom().setAvailability(true);
                booking.getOwner().setRoombooked(null);
                }
            }
             JOptionPane.showMessageDialog(null,"Data updated:"+bookedRoom);
        }
       catch(IndexOutOfBoundsException ex){
           JOptionPane.showMessageDialog(null,"out of bounds error.");
       }
     }
    }
    public void deletereservation(Student student , int roomid){
        int counter =0;
        for(Roombooking booking : Roombooking.Roomlist){
            if(booking.getOwner().getID() == student.getID() && booking.getBookedroom().getRoomID() == roomid){
                Roombooking.Roomlist.remove(booking);
                break;
            }
            counter++;
        }
    }
}


