import javax.swing.JOptionPane;


public class Librarianlistcontrol {
    
    public String viewfeedback(int bookid , int studentid){
        for(bookreservation booking: bookreservation.Booklist){
            if(booking.getBook().getID() == bookid && booking.getOwner().getID() == studentid){
                return booking.getFeedback();
            }
        }
        return"reservation not found";
    }
    
    public void viewanalytics(){
        try{
        int totalbookreservation = (bookreservation.Booklist.size());
        int totalroomreservation = (Roombooking.Roomlist.size());
        int totalstudentsborrowed = 0;
        for(Student student : Student.students){
            totalstudentsborrowed += student.getReservedbooks();
        }
        JOptionPane.showMessageDialog(null,"total book reservation:"+totalbookreservation+"\ntotal room reservation:"+totalroomreservation+"\ntotal students borrowed:"+totalstudentsborrowed);
    }
     catch(IndexOutOfBoundsException e){
     JOptionPane.showMessageDialog(null,"Index out of bounds error.");
}
}
    public void manageactivity(){
        
    }
    
    
}
