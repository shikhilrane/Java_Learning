package _31_SOLID_Principles._05_Dependency_Inversion_Principle_DIP._02_Solution;

public class MainClass {
    public static void main(String[] args) {
        UserService u1 = new UserService(new MongoDBDatabase());
        u1.saveUser("Shikhil");

        UserService u2 = new UserService(new MySQLDatabase());
        u2.saveUser("SKR");
    }
}
