package _31_SOLID_Principles._05_Dependency_Inversion_Principle_DIP._01_Problem;

public class MySQLDatabase {
    public void saveData(String data){
        System.out.println("Saving data in MySQL: " + data);
    }
}
