class Person {

    String name;
    String city;

    Person(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public void getPersonDetails() {
        System.out.println("Name :" + name);
        System.out.println("City :" + city);
    }

}

class Employee extends Person {

    Employee(int id, double salary) {
        super("Prudhvi", "Hyderabad");
        this.id = id;
        this.salary = salary;
    }

    int id;
    double salary;

    public void displayEmployeeDetails() {
        System.out.println("Employee Id :" + id);
        System.out.println("Employee Salary :" + salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(1, 230000.3);
        e1.displayEmployeeDetails();
        e1.getPersonDetails();

        // Employee e2=new Person("Prudhvi", "Hyderabad");

        Person p1 = new Employee(2, 300000.33);

    }
}