package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP._01_Problem;

import javax.naming.OperationNotSupportedException;

public class DevOpsEngineer implements Employee{
    @Override
    public void writeCode() throws OperationNotSupportedException {
        throw new OperationNotSupportedException();
    }

    @Override
    public void testCode() throws OperationNotSupportedException {
        throw new OperationNotSupportedException();
    }

    @Override
    public void deployApplication() {
        System.out.println("Deploying Application");
    }
}
