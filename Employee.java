public class Employee {

    void work() {
        System.out.println("Employee is working");
    }

    public static void main(String[] args) {

        Employee e1 = new Manager();
        Employee e2 = new Developer();

        e1.work();
        e2.work();
    }
}

class Manager extends Employee {

    void work() {
        System.out.println("Manager manages the team");
    }
}

class Developer extends Employee {

    void work() {
        System.out.println("Developer writes code");
    }
}