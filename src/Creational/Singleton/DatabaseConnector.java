package Creational.Singleton;


// Eager loading is thread safe while lazy loading is not thread safe
// because in eager loading is done at class initialization time
// while lazy loading is done at execution level

import java.util.concurrent.locks.ReentrantLock;

public class DatabaseConnector {
    // Eager Loading
//    private static final DatabaseConnector databaseConnector = new DatabaseConnector();

    public static ReentrantLock lock = new ReentrantLock();

    private static DatabaseConnector databaseConnector = null;

    private DatabaseConnector() {
    }

    public static DatabaseConnector getInstance() {
        try {
            lock.lock();
            //lazy loading
            if (databaseConnector == null) {
                databaseConnector = new DatabaseConnector();
            }
        } catch (RuntimeException exception) {

        } finally {
            lock.unlock();
        }
        return databaseConnector;
    }

    public void printMessage() {
        System.out.println("Class instance " + databaseConnector);
    }
}
