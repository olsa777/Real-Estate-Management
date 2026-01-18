import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Настройки подключения
    private static final String URL = "jdbc:postgresql://localhost:5432/java_project"; // замените на ваш БД
    private static final String USER = "postgres"; // ваш пользователь
    private static final String PASSWORD = "1"; // ваш пароль

    private static Connection connection = null;

    // Метод для получения подключения
    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Подключение к базе данных прошло успешно!");
            } catch (SQLException e) {
                System.out.println("Ошибка при подключении к базе данных: " + e.getMessage());
            }
        }
        return connection;
    }

    // Метод для закрытия подключения
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Подключение закрыто.");
            } catch (SQLException e) {
                System.out.println("Ошибка при закрытии подключения: " + e.getMessage());
            }
        }
    }

    // Тестирование подключения
    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            // Здесь можно выполнять SQL-запросы
        }
        DatabaseConnection.closeConnection();
    }
}
