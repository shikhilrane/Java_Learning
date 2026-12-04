package _31_SOLID_Principles._05_Dependency_Inversion_Principle_DIP._01_Problem;

public class UserService {
    private MySQLDatabase database1 = new MySQLDatabase();

    private MongoDBDatabase database2 = new MongoDBDatabase();

    public void saveUserInMySQL(String user){
        database1.saveData(user);
    }

    public void saveUserInMongo(String user){
        database2.storeDocument(user);
    }
}

/*
    Problem in the Code (Dependency Inversion Principle - DIP)
        1. The `UserService` class directly creates objects of `MySQLDatabase` and `MongoDBDatabase` using the `new` keyword.
        2. `UserService` is a high-level module responsible for user-related business logic, but it is tightly coupled to low-level database classes.
        3. If we want to switch from MySQL to MongoDB or introduce another database, we need to modify the `UserService` class.
        4. `UserService` also depends on the specific methods of each database class, such as `saveData()` and `storeDocument()`.
        5. This makes the code less flexible, harder to maintain, and difficult to extend.

    Why does this violate DIP?
        According to DIP:
        - High-level modules should not depend directly on low-level modules. Both should depend on abstractions.
        - Abstractions should not depend on details. Details should depend on abstractions.
        Here, `UserService` directly depends on concrete database classes instead of a common abstraction (interface).

    Conclusion: The `UserService` class is tightly coupled to specific database implementations. We should introduce a common interface so that both high-level and low-level modules depend on an abstraction. This follows the Dependency Inversion Principle.
*/