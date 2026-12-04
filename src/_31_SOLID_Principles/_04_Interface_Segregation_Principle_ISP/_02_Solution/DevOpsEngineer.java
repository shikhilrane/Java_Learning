package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP._02_Solution;

public class DevOpsEngineer implements Deployer {
    @Override
    public void deployApplication() {
        System.out.println("Deploying Application");
    }
}
