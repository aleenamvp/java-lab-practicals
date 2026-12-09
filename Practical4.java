class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double total() {
        return salary;
    }
}

// Single inheritance
class Manager extends Employee {
    double bonus;

    Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    @Override
    double total() {
        return super.total() + bonus;
    }
}

// Multilevel inheritance
class Director extends Manager {
    double stock;

    Director(String name, double salary, double bonus, double stock) {
        super(name, salary, bonus);
        this.stock = stock;
    }

    @Override
    double total() {
        return super.total() + stock;
    }
}

public class Practical4 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Lily", 40000);
        Employee e2 = new Manager("Misty", 60000, 15000);
        Employee e3 = new Director("Ash", 100000, 30000, 20000);

        System.out.println(e1.name + ": " + e1.total());
        System.out.println(e2.name + ": " + e2.total());
        System.out.println(e3.name + ": " + e3.total());
    }
}
