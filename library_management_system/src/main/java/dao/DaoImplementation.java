package dao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.Scanner;
import entity.Book;
import entity.Library;
import entity.Status;

public class DaoImplementation implements Dao {

    Scanner sc = new Scanner(System.in);

    // ---------------- SAVE LIBRARY -------------------
    @Override
    public boolean saveLibrary(Library library) {
        String query = "INSERT INTO library(library_id, library_location, library_name, email, phone, librarian_name) "
                     + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, library.getLibrary_id());
            ps.setString(2, library.getLibrary_location());
            ps.setString(3, library.getLibrary_name());
            ps.setString(4, library.getEmail());
            ps.setLong(5, library.getPhone());
            ps.setString(6, library.getLibrarian_name());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ---------------- ADD BOOK ------------------
    @Override
    public boolean addBook(Book book) {

        String query = "INSERT INTO book(book_id, title, author, price, published_date, issue_date, status, library_id) "
                     + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, book.getBook_id());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setDouble(4, book.getPrice());
            ps.setDate(5, Date.valueOf(book.getPublished_date()));
            ps.setDate(6, Date.valueOf(book.getIssue_date()));
            ps.setString(7, book.getStatus().toString());
            ps.setInt(8, book.getLibrary_id());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ---------------- CHECK IF LIBRARY EXISTS -------------------
    @Override
    public boolean isLibary_idPresent(int library_id) {
        String query = "SELECT library_id FROM library WHERE library_id = ?";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
        	int library_id1 = sc.nextInt();
            ps.setInt(1, library_id1);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ---------------- GENERATE LIBRARY ID ------------------
    @Override
    public int generateLibrary_id() {
        String query = "SELECT COALESCE(MAX(library_id), 0) FROM library";

        try (Connection con = new CreateConnection().getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            if (rs.next()) return rs.getInt(1) + 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1;
    }

    // ---------------- GENERATE BOOK ID ------------------
    @Override
    public int generateBookId() {
        String query = "SELECT COALESCE(MAX(book_id), 0) FROM book";

        try (Connection con = new CreateConnection().getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            if (rs.next()) return rs.getInt(1) + 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1;
    }

    // ---------------- GET BOOK BY ID -------------------
    @Override
    public LinkedList<Book> getBookById(int bookId) {

        LinkedList<Book> list = new LinkedList<>();
        String query = "SELECT * FROM book WHERE book_id = ?";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) list.add(extractBook(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ---------------- GET BOOKS BY LIBRARY ID -------------------
    @Override
    public LinkedList<Book> getBookByLibraryId(int libId) {

        LinkedList<Book> list = new LinkedList<>();
        String query = "SELECT * FROM book WHERE library_id = ?";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, libId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) list.add(extractBook(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ---------------- GET BOOKS BY AUTHOR -------------------
    @Override
    public LinkedList<Book> getBookByAurthor(String author) {

        LinkedList<Book> list = new LinkedList<>();
        String query = "SELECT * FROM book WHERE author = ?";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, author);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) list.add(extractBook(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ---------------- UPDATE BOOK -------------------
    @Override
    public int updateBookTable(int bookID, int choice) {

        String query = null;

        switch (choice) {
            case 1: query = "UPDATE book SET title=? WHERE book_id=?"; break;
            case 2: query = "UPDATE book SET author=? WHERE book_id=?"; break;
            case 3: query = "UPDATE book SET price=? WHERE book_id=?"; break;
            case 4: query = "UPDATE book SET published_date=? WHERE book_id=?"; break;
            case 5: query = "UPDATE book SET issue_date=? WHERE book_id=?"; break;
            case 6: query = "UPDATE book SET status=? WHERE book_id=?"; break;
            case 7: query = "UPDATE book SET library_id=? WHERE book_id=?"; break;
        }

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            switch (choice) {
                case 3:
                    ps.setDouble(1, sc.nextDouble());
                    break;

                case 4:
                	break;
                case 5:
                    sc.nextLine(); // consume previous newline
                    System.out.print("Enter issue date (yyyy-mm-dd): ");
                    String issueDate = sc.nextLine();
                    ps.setDate(1, Date.valueOf(LocalDate.parse(issueDate)));
                    break;


                case 6:
                    System.out.println("1.AVAILABLE 2.ISSUED 3.LOST");
                    int s = sc.nextInt();
                    Status st = (s == 1) ? Status.AVILABLE : (s == 2) ? Status.ISSUED : Status.LOST;
                    ps.setString(1, st.toString());
                    break;

                default:
                    ps.setString(1, sc.nextLine());
            }

            ps.setInt(2, bookID);
            return ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    // ---------------- DELETE BOOK -------------------
    @Override
    public int deleteBookById(int id) {

        String query = "DELETE FROM book WHERE book_id=?";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            return ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ---------------- DELETE LIBRARY -------------------
    @Override
    public int deleteLibraryById(int id) {

        String query = "DELETE FROM library WHERE library_id=?";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            return ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ---------------- EXTRACT BOOK -------------------
    private Book extractBook(ResultSet rs) throws SQLException {

        Book b = new Book();

        b.setBook_id(rs.getInt("book_id"));
        b.setTitle(rs.getString("title"));
        b.setAuthor(rs.getString("author"));
        b.setPrice(rs.getDouble("price"));
        b.setPublished_date(rs.getDate("published_date").toLocalDate());
        b.setIssue_date(rs.getDate("issue_date").toLocalDate());
        b.setLibrary_id(rs.getInt("library_id"));
        b.setStatus(Status.valueOf(rs.getString("status")));

        return b;
    }

    // ---------------- IS BOOK PRESENT? -------------------
    @Override
    public boolean isBookIdPresent(int id) {
        String query = "SELECT book_id FROM book WHERE book_id=?";

        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            return ps.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ---------------- CORRECTED METHOD NAME -------------------
    @Override
    public boolean isLibaryIdPresent(int id) {
        return isLibary_idPresent(id);
    }

    @Override
    public int updateLibraryTable(int id, int choice) {

    	String query = null;

    	switch (choice) {
    	    case 1:
    	        query = "UPDATE library SET library_name=? WHERE library_id=?";
    	        break;
    	    case 2:
    	        query = "UPDATE library SET library_location=? WHERE library_id=?";
    	        break;
    	    case 3:
    	        query = "UPDATE library SET email=? WHERE library_id=?";
    	        break;
    	    case 4:
    	        query = "UPDATE library SET phone=? WHERE library_id=?";
    	        break;
    	    case 5:
    	        query = "UPDATE library SET librarian_name=? WHERE library_id=?";
    	        break;
    	    default:
    	        query = null;
    	}


        try (Connection con = new CreateConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (choice == 4) {
                ps.setLong(1, sc.nextLong());
            } else {
                ps.setString(1, sc.nextLine());
            }

            ps.setInt(2, id);
            return ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
