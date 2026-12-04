package _31_SOLID_Principles._04_Interface_Segregation_Principle_ISP._01_Problem;

import javax.naming.OperationNotSupportedException;

public interface Employee {
    void writeCode() throws OperationNotSupportedException;
    void testCode() throws OperationNotSupportedException;
    void deployApplication() throws OperationNotSupportedException;
}

/*
    Problem in the Code (Interface Segregation Principle - ISP)
        1. The `Employee` interface contains three methods: `writeCode()`, `testCode()`, and `deployApplication()`.
        2. Every employee class is forced to implement all three methods, even if some operations are not part of their responsibilities.
        3. `BackendDeveloper` can write and test code but does not deploy applications. Therefore, it throws an `OperationNotSupportedException` in `deployApplication()`.
        4. `DevOpsEngineer` is responsible for deployment but does not write or test code. Therefore, it throws exceptions in `writeCode()` and `testCode()`.
        5. `QAEngineer` is responsible for testing code but does not write code or deploy applications. Therefore, it throws exceptions in `writeCode()` and `deployApplication()`.

    Why does this violate ISP?
        According to ISP, a class should not be forced to implement methods that it does not need.
        Here, the `Employee` interface contains multiple responsibilities and forces every implementing class to provide implementations for unrelated methods.

    Conclusion: The `Employee` interface is too large and should be divided into smaller, role-specific interfaces so that each employee implements only the operations relevant to their responsibilities.
*/