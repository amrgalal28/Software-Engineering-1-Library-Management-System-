import java.io.FileReader;
import java.io.FileWriter;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class BookReservationcontroller {
    
    String connectionURL= "jdbc:derby://localhost:1527/Library";
    String username = "G15";
    String password = "G15";
    public boolean checkavailablility(Book book){
        if(book.availability){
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
    
    public boolean checkID(int id){
        for(Student student : Student.students){
            if(student.getID() == id){
                return true;
            }
        }
        return false;
    }
    public Book Getbook(int id){
        for(Book book : Book.books){
            if(book.getID() == id){
                return book;
            }
        }
        return null;
    }
    public void returnbook(Book book){
        for(bookreservation booking :bookreservation.Booklist){
            if(booking.getBook() == book){
                booking.setFeedback(givefeedback(booking));
                break;
            }
        }
        book.setQuantity(book.getQuantity()+1);
        if(!book.availability){
            book.availability = true;
        }
        
    }
    
    public void reservebook(Book book ,Student student , String sdate ,String edate){
        boolean id = checkID(student.getID());
        boolean date = checkdate(sdate,edate);
        boolean availability = book.availability;
       
            try {
                 if(id==true && date == true && availability){
            Connection conn = DriverManager.getConnection(connectionURL, username, password);
            Statement st = conn.createStatement();
            String sql = "INSERT INTO Bookreservation (BookID, Student_ID,sdate,edate) VALUES ("+book.getID()+","+student.getID()+","+sdate+","+edate+");";
            String sq2 = "UPDATE Book SET quantity="+(book.getQuantity()-1)+" WHERE ID="+book.getID()+";";
            st.executeUpdate(sql);
            st.executeUpdate(sq2);
            st.close(); conn.close(); }
                 else{
                     JOptionPane.showMessageDialog(null,"your request has been rejected, check your data again.");
                 }
            
            }
            
            catch (SQLException ex) {
            System.out.println("Connect failed ! ");
            if(id==true && date == true && availability){
                new bookreservation(student,book,sdate,edate);
                student.setReservedbooks(student.getReservedbooks()+1);
                book.setQuantity(book.getQuantity()-1);
                JOptionPane.showMessageDialog(null,"your request has been accepted.");
                try{
                    FileWriter myWriter = new FileWriter ("Bookreservations.text",true);
                    myWriter .write(""+book.getName()+","+student.getFullname());
                    myWriter .write(System.getProperty("line.separator"));
                    myWriter .write(""+"//"+book.getID()+","+student.getEmail()+","+book.getAuthor()+","+book.getGenre()+"//");
                    myWriter .write(System.getProperty("line.separator"));
                    myWriter .write("---------------------------------------------");
                    myWriter .write(System.getProperty("line.separator"));
                    myWriter .close();
                    JOptionPane.showMessageDialog(null,"the data is writren in the text file");
                }
                catch(Exception e){
                JOptionPane.showMessageDialog(null,"error occured while writing in the text file");
                }
            }
        
    
            else{
            JOptionPane.showMessageDialog(null,"your request has been rejected, check your data again.");
            }
            
            }
    }
    
    
    
    public void Returnbooking(Student student , Book book){
         try{
           Connection conn = DriverManager.getConnection(connectionURL, username, password);
            Statement st = conn.createStatement();
           String sq1 = "UPDATE Book SET availability="+(true)+" WHERE ID="+book.getID()+";";
            String sq2 = "UPDATE Book SET quantity="+(book.getQuantity()+1)+" WHERE ID="+book.getID()+";";
            if(book.availability == false){
            st.executeUpdate(sq1);
            }
            st.executeUpdate(sq2);
            st.close(); conn.close();
            JOptionPane.showMessageDialog(null,"Data inserted into the database");
        }
        catch(Exception e){
             JOptionPane.showMessageDialog(null,"connection failed");
        
       try{
            int bookid = book.getID();
            int studentid = student.getID();
            for(bookreservation booking : bookreservation.Booklist){
                if(booking.getBook().getID() == bookid && booking.getOwner().getID() == studentid){
                    if(booking.getBook().availability == false){
                    booking.getBook().setAvailability(true);
                    }
                    booking.getBook().setQuantity(book.getQuantity()+1);
                    givefeedback(booking);
                }
            }
             JOptionPane.showMessageDialog(null,"Data updated:"+book);
             
        }
       catch(IndexOutOfBoundsException ex){
           JOptionPane.showMessageDialog(null,"out of bounds error.");
       }
     }
    }
    
    public void deletereservation( int bookid){
        int counter =0;
        for(bookreservation booking : bookreservation.Booklist){
            if(booking.getBook().getID() == bookid){
                Roombooking.Roomlist.remove(booking);
                break;
            }
            counter++;
        }
    }
    
    
    public void searchmaterial(){
       int id = Integer.parseInt(JOptionPane.showInputDialog("enter book id"));
       boolean found = false;
       for(Book book : Book.books){
           if(book.getID() == id){
            JOptionPane.showMessageDialog(null,book);
            found = true;
            break;
           }
       }
       if(found == false){
            JOptionPane.showMessageDialog(null,"the book is not found, check your inserted data again.");
       }
    }
    
    public String givefeedback(bookreservation b){
        String ans = JOptionPane.showInputDialog("enter feedback");
        b.setFeedback(ans);
        return ans;
    }
}
