package _31_SOLID_Principles._05_Dependency_Inversion_Principle_DIP._01_Problem;

public class MongoDBDatabase {
    public void storeDocument(String data){
        System.out.println("Storing document in MongoDB: " + data);
    }
}
