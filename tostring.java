class Employee {
    int eid;
    String ename;
    String dest;
    double salary;

    Employee(int eid, String ename, String dest, double salary) {
        this.eid = eid;
        this.ename = ename;
        this.dest = dest;
        this.salary = salary;
    }

    public String toString() {
        return "Employee id : "+eid+
        "\nEmployee dest : "+dest+
        "\nEmployee salary : "+salary+
        "\nEmployee name : "+ename;
    }
}


class tostring {
    public static void main(String[] args) {
        System.err.println("Hello Gaurav ");
        Employee e = new Employee(101, "Guarav", "Developer", 20000);

        String x = e.toString();
        // System.out.println(e);
        System.out.println(x);
    }
}
