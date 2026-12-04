package _31_SOLID_Principles._05_Dependency_Inversion_Principle_DIP._02_Solution;

public class UserService {
    private Database database;

    public UserService(Database database) {
        this.database = database;
    }

    public void saveUser(String user){
        database.save(user);
    }
}

/*
    Solution (Dependency Inversion Principle - DIP)
        1. We created a common `Database` interface containing the `save()` method.
        2. Both `MySQLDatabase` and `MongoDBDatabase` implement the `Database` interface.
        3. Instead of directly creating database objects, the `UserService` class now depends on the `Database` interface (abstraction).
        4. We used **Constructor Injection** to pass the database implementation to the `UserService` class.
        5. The `UserService` class no longer needs to know which database implementation is being used. It simply calls the `save()` method through the `Database` interface.
        6. In the `MainClass`, we can pass either `MySQLDatabase` or `MongoDBDatabase` while creating a `UserService` object.
        7. If we want to switch databases or introduce a new database, we can do so without modifying the `UserService` class.

    Conclusion: Both high-level and low-level modules now depend on the `Database` abstraction instead of depending directly on concrete implementations. This reduces tight coupling and makes the code more flexible, maintainable, and extensible. This follows the Dependency Inversion Principle.

    Important Concepts:
        - `Database` → Abstraction (Interface)
        - `MySQLDatabase` and `MongoDBDatabase` → Concrete Implementations
        - `UserService` → High-level Module
        - Constructor Injection → Passing dependencies through the constructor
*/