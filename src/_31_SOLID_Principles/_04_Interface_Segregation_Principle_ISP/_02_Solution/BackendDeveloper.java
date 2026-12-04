package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP._02_Solution;


public class BackendDeveloper implements Coder, Tester {
    @Override
    public void writeCode() {
        System.out.println("Writing Code");
    }

    @Override
    public void testCode() {
        System.out.println("Testing Code");
    }
}
