package composite;

public class Client {

    public static void main(String[] args) {

        // Developers
        Employee dev1 = new Developer("abc", "backend");
        Employee dev2 = new Developer("efg", "frontend");
        Employee dev3 = new Developer("hij", "mobile");

        // Managers
        Manager engineeringManager = new Manager("Roy", "engg");
        engineeringManager.addEmployee(dev1);
        engineeringManager.addEmployee(dev2);

        Manager productManager = new Manager("Arav", "prod");
        productManager.addEmployee(dev3);

        // top-level composite
        Manager ceo = new Manager("Prasid", "CEO");
        ceo.addEmployee(engineeringManager);
        ceo.addEmployee(productManager);

        //  full organization
        ceo.showDetails();
        //manager and leaf

        //engineeringManager.showDetails();


    }
}

