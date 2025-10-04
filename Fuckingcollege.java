public class Fuckingcollege {


    // Attributes
    String name;
    int age;
    String Areyourparentsdivorsed;
    Boolean Answer;


    // Constructor
    public Fuckingcollege(String name , int age , String Areyourparentsdivorsed , boolean Answer) {
         this.name = name;
         this.age = age;
         this.Areyourparentsdivorsed = Areyourparentsdivorsed;
         this.Answer = true;
    }


     // Method to display whatever is this
    public void introduce(){
         System.out.println(" My name is: " + name);
         System.out.println(" I'm: " + age + " yrs old <3 ");
         System.out.println(" Are your parents divorced Honey? " + Areyourparentsdivorsed);
         System.out.println(" ANSWER BITCH! ");
         System.out.println(" TRUE OR NOT? " + Answer );
    }
}
