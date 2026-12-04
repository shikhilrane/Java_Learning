package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP._01_Problem;

import javax.naming.OperationNotSupportedException;

public class BackendDeveloper implements Employee{
    @Override
    public void writeCode() {
        System.out.println("Writing Code");
    }

    @Override
    public void testCode() {
        System.out.println("Testing Code");
    }

    @Override
    public void deployApplication() throws OperationNotSupportedException {
        throw new OperationNotSupportedException();
    }
}
