package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP._01_Problem;

import javax.naming.OperationNotSupportedException;

public class QAEngineer implements Employee{
    @Override
    public void writeCode() throws OperationNotSupportedException {
        throw new OperationNotSupportedException();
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
