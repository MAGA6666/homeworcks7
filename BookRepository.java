import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private final Connection connection;

    public BookRepository(Connection connection) {
        this.connection = connection;
    }

    public void createTable() throws SQLException {
        try (Statement st = connection.createStatement()) {
            st.executeUpdate("CREATE TABLE books (id INT PRIMARY KEY, title VARCHAR(100), author VARCHAR(100), pub_year INT)");
        }
    }

    public void insert(Book book) throws SQLException {
        String sql = "INSERT INTO books VALUES (" + book.getId() + ", '" + book.getTitle() + "', '" + book.getAuthor() + "', " + book.getYear() + ")";
        try (Statement st = connection.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public List<Book> findAll() throws SQLException {
        List<Book> result = new ArrayList<>();
        String sql = "SELECT id, title, author, pub_year FROM books";
        try (Statement st = connection.createStatement();
             ResultSet rows = st.executeQuery(sql)) {
            while (rows.next()) {
                result.add(new Book(
                        rows.getInt("id"),
                        rows.getString("title"),
                        rows.getString("author"),
                        rows.getInt("pub_year")
                ));
            }
        }
        return result;
    }

    public List<Book> findAfterYear(int minYear) throws SQLException {
        List<Book> result = new ArrayList<>();
        String sql = "SELECT id, title, author, pub_year FROM books WHERE pub_year > " + minYear;
        try (Statement st = connection.createStatement();
             ResultSet rows = st.executeQuery(sql)) {
            while (rows.next()) {
                result.add(new Book(
                        rows.getInt("id"),
                        rows.getString("title"),
                        rows.getString("author"),
                        rows.getInt("pub_year")
                ));
            }
        }
        return result;
    }
}