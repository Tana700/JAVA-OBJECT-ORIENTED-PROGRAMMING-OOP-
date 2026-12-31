package Constructor;

class Student{
   private String name;

    // Constructor
    Student(String name){
        this.name = name;
    }
    public String getName() {
        return name;
    }
    // public void setName(String name) {
    //     this.name = name;
    // }
}
public class LaunchConstructor1 {
    public static void main(String[] args) {
        Student s1 = new Student("Tanatswa");
        System.out.println("Name : " + s1.getName());
    }
}