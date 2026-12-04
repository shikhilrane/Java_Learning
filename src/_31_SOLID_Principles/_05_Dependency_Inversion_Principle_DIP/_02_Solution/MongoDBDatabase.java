package _31_SOLID_Principles._05_Dependency_Inversion_Principle_DIP._02_Solution;

public class MongoDBDatabase implements Database {
    public void save(String user){
        System.out.println("Storing document in MongoDB: " + user);
    }
}
