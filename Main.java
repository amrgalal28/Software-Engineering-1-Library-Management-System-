import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Main {
    public static void main(String[] args) {
     Book.books.add(new Book(22 , "intro to programming" , "programming", "mohamed" , 3 , true));
     Book.books.add(new Book(11 , "probability" , "mathematics", "ali" , 1 , true));
     Book.books.add(new Book(14 , "statics" , "mathematics", "omar" , 2 , true));
     Book.books.add(new Book(18 , "Physics" , "mathematics", "mohanad" , 3 , true));
     Book.books.add(new Book(25 , "advanced english" , "language", "sara" , 0 , false));
     Book.books.add(new Book(23 , "basics french" , "language", "ahmed" , 2 , true));
     Book.books.add(new Book(22 , "history of egypt" , "History", "kamal" , 1 , true));
     
     Room.rooms.add( new Room(150 , 1 , 5 , true));
     Room.rooms.add( new Room(151 , 1 , 8 , true));
     Room.rooms.add( new Room(152 , 1 , 12 , true));
     Room.rooms.add( new Room(153 , 2 , 5 , true));
     Room.rooms.add( new Room(154 , 2 , 8 , true));
     Room.rooms.add( new Room(155 , 2 , 12 , true));
     Room.rooms.add( new Room(156 , 2 , 5 , false));
    
      Login_application start = new Login_application();
      start.setVisible(true);
    }
}