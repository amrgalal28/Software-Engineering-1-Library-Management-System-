import com.sun.jdi.connect.spi.Connection;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;


public class Adminlistcontrol {
        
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
    
    public boolean checkID(int id){
      for(Book book : Book.books){
          if(book.getID() == id){
              return true;
          }
      }
      return false;
    }
    
    public Book searchmaterial(int id){
        for(int i = 0 ;i<(Book.books.size()-1);i++){
            if(Book.books.get(i).getID() == id){
                return Book.books.get(i);
            }
        }
        return null;
    }
    
   public void addbook(int id, String name , String genre ,String author , int quantity , boolean availability) throws IOException{
    // Check if the book with the given ID already exists
    boolean bookcheck = checkID(id);
    
    // If the book already exists, increment its quantity and show a message
    if(bookcheck){
        Book book = searchmaterial(id);
        book.setQuantity(book.getQuantity()+1);
        JOptionPane.showMessageDialog(null,"book already exists, added new one.");
    }
    // If the book doesn't exist
    else{
        // Check if the quantity is non-negative
        if (quantity < 0) {
            JOptionPane.showMessageDialog(null, "Error: Quantity must be a non-negative integer.");
            return;
        }
        try {
            // Establish a connection to the database
            java.sql.Connection conn = DriverManager.getConnection(connectionURL,username ,password );
            Statement st;
            st = conn.createStatement();
            
            // Define the SQL query to insert the book into the database
            String sql = "INSERT INTO Book (id, name, genre, author, quantity, availability) " +"VALUES (" + id + ", '" + name + "', '" + genre + "', '" + author + "', " + quantity + ", " + availability + ")";
            
            // Execute the SQL query to insert the book
            st.executeUpdate(sql);
            st.close();
            conn.close();
            
            // Show a success message
            JOptionPane.showMessageDialog(null, "The book is added successfully.");
        } catch (SQLException ex) {
            // Print the stack trace of the SQL exception
            ex.printStackTrace();
            
            // Show an error message indicating that the book was added to a file instead
            JOptionPane.showMessageDialog(null, "Error:Book was added in File instead!");
            
            // Create a new Book object with the provided information
            Book book = new Book(id, name, genre, author, quantity, availability);
            
            // Write the book information to a text file
            try{
                FileWriter myWriter = new FileWriter ("Book.text",true);
                myWriter .write(""+book.getName()+",");
                myWriter .write(System.getProperty("line.separator"));
                myWriter .write(""+"//"+book.getID()+","+book.getAuthor()+","+book.getGenre()+"//");
                myWriter .write(System.getProperty("line.separator"));
                myWriter .write("---------------------------------------------");
                myWriter .write(System.getProperty("line.separator"));
                myWriter .close();
                JOptionPane.showMessageDialog(null,"the data is writren in the text file");
            }
            catch(Exception e){
                // Show an error message if writing to the file fails
                JOptionPane.showMessageDialog(null,"error occured while writing in the text file");
            }
        }
    }
    }

    
    
   public void removeBook(int id, String name) {
    // Check if the book with the given ID exists
    boolean bookCheck = checkID(id);
    
    // If the book exists
    if (bookCheck) {
        try {
            // Initialize a counter variable
            int counter = -1;
            
            // Iterate through the list of books
            for (Book book : Book.books) {
                // If the book ID matches the provided ID
                if (book.getID() == id) {
                    // Establish a connection to the database
                    java.sql.Connection conn = DriverManager.getConnection(connectionURL, username, password);
                    
                    // Define the SQL query to delete the book
                    String sql = "DELETE FROM Book WHERE ID=" + id + ";";
                    
                    // Create a statement and execute the SQL query
                    Statement st = conn.createStatement();
                    st.executeUpdate(sql);
                    
                    // Close the statement and connection
                    st.close();
                    conn.close();
                    
                    // Show a success message and exit the loop
                    JOptionPane.showMessageDialog(null, "The book is deleted successfully.");
                    break;
                }
                
                // Increment the counter
                counter++;
            }
        } catch (IndexOutOfBoundsException e) {
            // Show a message for IndexOutOfBoundsException
            JOptionPane.showMessageDialog(null, "IndexOutOfBoundsException occurred.");
        } catch (SQLException e) {
            

          String isbnToSearch =String.valueOf(id); // ISBN to search
          String titleToSearch = name; // Title to search
    
          // Create a temporary file to store the updated content
           File tempFile = new File("temp.txt");

         try (BufferedReader reader = new BufferedReader(new FileReader("books.txt"));
         BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

         String line;

         while ((line = reader.readLine()) != null) {
            String[] parts = line.split(" ");

            if (parts.length < 3) {
                System.out.println("Invalid Line Format");
                continue;
            }

            String isbn = parts[0].trim();
            String title = parts[1].trim();
            String author = parts[2].trim();

            // Check if ISBN is exactly four digits long
            if (isbn.length() != 4) {
                String radioText = "Invalid ISBN";
                System.out.println("Invalid ISBN");
                continue;
            }

            if (isbn.equals(isbnToSearch) && title.equals(titleToSearch)) {
                // Skip this line, effectively removing it
                boolean option =true;
                if (option == true) {
                    // Do not call deleteLine here, just skip writing this line
                    continue;
                } else {
                    // User canceled the removal, write the line to the temporary file
                    writer.write(line);
                    writer.newLine();
                }
            } else {
                // Write the line to the temporary file
                writer.write(line);
                writer.newLine();
            }
        }
        } catch (IOException ex) {
         String radioText = "Error Reading or Writing File";
         e.printStackTrace();
          return;}
            // Show a generic error message for other exceptions
            JOptionPane.showMessageDialog(null, "Error exception occurred.");
        }
    } else {
        // Show a message if the book is not found
        JOptionPane.showMessageDialog(null, "The book is not found, please check your inserted data again.");
    }
}


    
    
    public void updatebook(int id, String name , String genre ,String author , int quantity , boolean availability){
       // Check if the book with the given ID exists
       boolean bookFound = checkID(id);

       // Check if any of the required fields (name, genre, author) are empty
       boolean isEmpty = name.isBlank() || genre.isBlank() || author.isBlank();

      // If the book exists and all required fields are filled
      if (bookFound ) {
     try {
        // Establish a connection to the database
        java.sql.Connection conn = DriverManager.getConnection(connectionURL, username, password);

        // Define the SQL query to update the book information
        String sql = "UPDATE Book SET name=?, genre=?, author=?, quantity=?, availability=? WHERE id=?";

        // Create a prepared statement with the SQL query
        PreparedStatement pstmt = conn.prepareStatement(sql);
        
        // Set the parameters for the prepared statement
        pstmt.setString(1, name);
        pstmt.setString(2, genre);
        pstmt.setString(3, author);
        pstmt.setInt(4, quantity);
        pstmt.setBoolean(5, availability);
        pstmt.setInt(6, id);
        
        // Execute the update query and get the number of rows updated
        int rowsUpdated = pstmt.executeUpdate();
        
        // Close the prepared statement and connection
        pstmt.close();
        conn.close();

        // Show appropriate message based on the update result
        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(null, "The book was updated successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Failed to update the book.");
        }
    } catch (SQLException e) {
        // Print the stack trace of the SQL exception
        e.printStackTrace();
        
        // Show an error message indicating the SQL error
        JOptionPane.showMessageDialog(null, "SQL error occurred: " + e.getMessage());
        
        try (FileWriter myWriter = new FileWriter("addbook.txt", true)) {
            // Write each piece of book information to the file
            myWriter.write(System.getProperty("line.separator"));
            myWriter.write("ISBN: " + id + "\n");
            myWriter.write("Book title: " + name + "\n");
            myWriter.write("Book genre: " + genre + "\n");
            myWriter.write("quantity: " + quantity + "\n");
            myWriter.write("availability: " + availability + "\n");
            
            // Show success message
        } catch (Exception ex) {
            // Show error message if writing to file fails
            System.err.println("An error occurred while writing to the file.");
            ex.printStackTrace();
            // Return from method
            return;
        }
    }
}     else {
    // Show message if the book was not found or required fields are empty
    JOptionPane.showMessageDialog(null, "The book was not found. Please check the ID.");
}
}}

