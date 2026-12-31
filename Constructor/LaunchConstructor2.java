package Constructor;
class Dog{
    private int cost;
    private String name;
    private String colour;

    Dog(int cost,String name,String colour){
          this.cost = cost;
          this.name = name;
          this.colour = colour;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }
 
}
public class LaunchConstructor {
    public static void main(String[] args) {
        Dog d1 = new Dog(15,"Bruno", "Black" );
            System.out.println(d1.getCost());
            System.out.println(d1.getName());
            System.out.println(d1.getColour());

            Dog d2 = new Dog(20,"Max", "Brown" );
            System.out.println(d2.getCost());
            System.out.println(d2.getName());
            System.out.println(d2.getColour());
    }
}
