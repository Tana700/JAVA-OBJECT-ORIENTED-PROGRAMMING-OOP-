class Learner{
    private int id;
    private String name;
    private String City;
        void setId(int Id){
       this.id = Id;
    }
    void setName(String Name){
        this.name = Name;
    }
    void setCity(String cty){
        this.City = cty;
    }
    int getid(){
        return id;
    }
    String getname(){
        return name;
    }
    String getCity(){
        return City;
    }

}
public class LaunchLearner {
    public static void main(String[] args) {
        Learner learner = new Learner();
          learner.setId(15);
          learner.setName("Boss Tana");
          learner.setCity("Harare");
          System.out.println("Your id is : "+learner.getid());
          System.out.println("Your name is : "+learner.getname());
          System.out.println("Your stay in : "+learner.getCity());
         System.out.println("****************************");
          Learner learner2 = new Learner();
         learner2.setId(20);
          learner2.setName("Boss Taflo");
          learner2.setCity("Granary");
          System.out.println("Your id is : "+learner2.getid());
          System.out.println("Your name is : "+learner2.getname());
          System.out.println("Your stay in : "+learner2.getCity());

    }
}
