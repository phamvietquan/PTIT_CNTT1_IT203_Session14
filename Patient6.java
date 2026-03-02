public class Patient6 {
    String name;
    int age;
    String department;

    public Patient6(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    @Override
    public String toString() {
        return name + "(" + age + "t)";
    }
}
