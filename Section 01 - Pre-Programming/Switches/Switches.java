import java.util.*;
class Switches
{

  void fruit(){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter any fruit name out of these (apple, banana, mango, orange, other): ");
    String fruit = sc.nextLine().toLowerCase();
    switch(fruit)
    {
      case "apple":
        System.out.println("Apples are rich in fiber and vitamin C.");
        break;
      case "banana":
        System.out.println("Bananas are rich in potassiam.");
        break;
      case "mango":
        System.out.println("Mangos are king of fruites.");
        break;
      case "orange":
        System.out.println("Oranges are great fruites, with vitamin C.");
        break;
      default:
        System.out.println("Sorry we dont have inforation about this fruit.");
        break;
    }
  }

  void grade()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter your grade(A / B / C / D / E / F): ");
    String fruit = sc.nextLine().toUpperCase();
    switch(fruit)
    {
      case "A":
        System.out.println("Excellent.");
        break;
      case "B":
        System.out.println("Good.");
        break;
      case "c":
        System.out.println("Fair.");
        break;
      case "D":
        System.out.println("Pass.");
        break;
      case "F":
        System.out.println("Fail.");
        break;
      default:
        System.out.println("Enter a valid Grade.");
        break;
    }   
  }

  public static void main(String[] args)
  {
    Switches s1 = new Switches();

    s1.fruit();
    s1.grade();
    
  }
}