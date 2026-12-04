package _31_SOLID_Principles._05_Dependency_Inversion_Principle_DIP._02_Solution;

public class MySQLDatabase implements Database {
    public void save(String user){
        System.out.println("Saving data in MySQL: " + user);
    }
}
