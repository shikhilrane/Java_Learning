package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP._02_Solution;

public interface Coder {
   void writeCode();
}


/*
    ### Solution (Interface Segregation Principle - ISP)
        1. We divided the large `Employee` interface into three smaller interfaces: `Coder`, `Tester`, and `Deployer`.
        2. The `Coder` interface contains only the `writeCode()` method.
        3. The `Tester` interface contains only the `testCode()` method.
        4. The `Deployer` interface contains only the `deployApplication()` method.
        5. `BackendDeveloper` implements `Coder` and `Tester` because it is responsible for writing and testing code.
        6. `DevOpsEngineer` implements only `Deployer` because it is responsible for deploying applications.
        7. `QAEngineer` implements only `Tester` because it is responsible for testing code.

    Conclusion: By splitting the large interface into smaller, role-specific interfaces, each class implements only the methods it actually needs. This avoids unnecessary methods and follows the Interface Segregation Principle.
*/