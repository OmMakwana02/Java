import java.util.*;

class Solve
{
  // Write a java program to chck weathe rthe given no.is divisible by 7 or not??
  void isDivisibleBy7()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int num = sc.nextInt();

    if (num%7 == 0){
      System.out.println(num + " is divisible by 7");
    }
    else
    {
      System.out.println(num + " is not divisible by 7");
    }
    sc.close();
  }

  // Write a java program to check weather the give char is vowel or consonant??
  void isVowel()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a character: ");
    char ch = sc.next().charAt(0);

    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
    {
      System.out.println(ch + " is a vowel.");
    }
    else
    {
      System.out.println(ch + " is a consonant.");
    }
    sc.close();
  }

  // write a java program to check wether the given char is uppercase char or lower case char??
  void isUpperOrLower()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a character: ");
    char ch = sc.next().charAt(0);
    int a = ch;

    if (a >= 65 && a <= 90)
    {
      System.out.println(ch + " is an uppercase character.");
    }
    else if (a >= 97 && a <= 122)
    { 
      System.out.println(ch + " is a lowercase character.");
    }
    else
    {
      System.out.println(ch + " is not an alphabetic character.");
    }
    sc.close(); 
  }
  // write a java program to check weather the age of person is eligible for voting or not??
  void isEligibleForVoting()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter your age: ");
    int age = sc.nextInt();
    
    if (age >= 18)
    {
      System.out.println("You are eligible for voting.");
    }
    else
    {
      System.out.println("You are not eligible for voting.");
    }
  }

  // Write a java program to check weather the given no. is positive or neg or 0??
  void isPositiveOrNegativeOrZero()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int num = sc.nextInt();

    if (num > 0)
    {
      System.out.println(num + " is a positive number.");
    } 
    else if (num < 0)
    {
      System.out.println(num + " is a negative number.");
    }
    else
    {
      System.out.println("The number is 0.");
    }
  }

  public static void main(String[] args)
  {
    Solve s1 = new Solve();
    Scanner sc = new Scanner(System.in); 


    while (true){
      System.out.println("\n");
      System.out.println(" 1.) Check no. is divisible by 7 or not. \n 2.) Check wether char is vowel or not. \n 3.) Check if char is in upper case or lower case. \n 4.) Check wether a person is eligible for voting or not. \n 5.) Check is the given no. is postive or negative or 0. \n 6.) Exit.");
      System.out.print("Enter your choice: ");
      int choice = sc.nextInt();
      switch (choice){
        case 1: {
          s1.isDivisibleBy7();
          break;
        }
        case 2: {
          s1.isVowel();
          break;
        }
        case 3: {
          s1.isUpperOrLower();
          break;
        }
        case 4: {
          s1.isEligibleForVoting();
          break;
        }
        case 5: {
          s1.isPositiveOrNegativeOrZero();
          break;
        }
        case 6: {
          System.out.println("Exiting...");
          System.exit(0);
        }
        default: {
          System.out.println("Invalid choice. Please try again.");
          break;
        }
      }
    }
  }
}



