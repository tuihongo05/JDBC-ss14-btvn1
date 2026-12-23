package ss14_btvn1;

public class Student {
    // thuoc tinh
    private String name;
    private int age;

    // constructor mac dinh
    public Student() {
    }

    // constructor tham so
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // phuong thuc

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
