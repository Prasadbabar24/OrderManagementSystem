package gettersetter;

public class Employee {
    private int id;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String n1) {
        name = n1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id1) {
        id = id1;
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setId(34);
        System.out.println(emp.getId());

        emp.setName("Bhagi");
        System.out.println("name :" + emp.getName());

    }
}
