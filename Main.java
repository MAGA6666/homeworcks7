import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:h2:mem:books";

        try (Connection connection = DriverManager.getConnection(url, "sa", "")) {
            BookRepository repo = new BookRepository(connection);
            repo.createTable();

            repo.insert(new Book(1, "Крестный отец", "Марио Пьюзо", 1969));
            repo.insert(new Book(2, "Золотой телёнок", "Илья Ильф, Евгений Петров", 1931));
            repo.insert(new Book(3, "Волк с Уолл-стрит", "Джордан Белфорт", 2007));
            repo.insert(new Book(4, "Мастер и Маргарита", "Михаил Булгаков", 1940));

            System.out.println("Все книги в базе:");
            for (Book b : repo.findAll()) {
                System.out.println("  " + b);
            }

            System.out.println("\nКниги после 1960 года:");
            for (Book b : repo.findAfterYear(1960)) {
                System.out.println("  " + b);
            }

        } catch (SQLException e) {
            System.out.println("Ошибка работы с базой: " + e.getMessage());
        }
    }
}