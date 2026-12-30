class Employee{
   private int id;
  private   String name;
   
  void setId(int i){
      id = i;
  }
  void setName(String n){
         name = n;
  }
  int getId(){
    return id;
  }
  String getName(){
    return name;
  }
}

public class LaunchEncp2 {
    public static void main(String[] args) {
       Employee employee = new Employee();
       employee.setId (5);
       employee.setName("Tana");
       System.out.println(employee.getId());
       System.out.println(employee.getName()); 
    }
}
