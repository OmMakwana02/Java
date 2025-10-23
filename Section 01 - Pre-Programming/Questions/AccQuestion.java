import java.util.*;
public class AccQuestion {

  void FizzBuzz()
  {
    System.out.println("\n------------------------ FizzBuzz ------------------------ ");
    
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the last number of range: ");
    int n = sc.nextInt();
    
    for(int i = 1; i <= n; i++)
    {
      if(i%3==0 && i%5==0)
      System.out.println("FizzBuzz");
      else if (i%3 == 0){
          System.out.println("Fizz");
        }
        else if(i%5==0){
          System.out.println("Buzz");
      }
      else{
        System.out.println(i);
      }
    }
  }
  
  // Write a java program to find factors of even no.s
  void factorsEven()
  {
    System.out.println("\n------------------------ Factors ------------------------ ");
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the range: ");
    int n = sc.nextInt();

    for (int i = 1; i<= n; i++)
    {
      if (n%i == 0)
        System.out.println(i);
    }
  }

  // WAJP to find count of factors of a given number
  void CountFactors()
  {
    System.out.println("\n------------------------ Count of Factors ------------------------ ");
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number: ");
    int n = sc.nextInt();
    int j = 0;

    for (int i = 1; i<= n; i++)
    {
      if (n%i == 0)
        j++;
    }
    System.out.println(j);
  }

  // Write a java program to check wether the given number is prime no. or not
  void IsPrime()
  {
    System.out.println("\n------------------------ Prime or not ------------------------ ");
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number: ");
    int n = sc.nextInt();
    int j = 0;

    for (int i = 1; i<= n; i++)
    {
      if (n%i == 0)
        j++;
    }

    if (j != 2)
    {
      System.out.println(n +" is not a Prime Number.");
    }
    else{
      System.out.println(n +" is a Prime Number.");
      // System.out.println();
    }
  }

  // Write a java program to print all the prime numbers from the range 1 to 20
  int CheckPrime(int n){
    int number = n;
    int j = 0;

    for (int i = 1; i<= n; i++)
    {
      if (number%i == 0)
        j++;
    }

    if (j != 2)
    {`
      return -1;
    }
    else{
      return 1;
    }
    
  }
  void PrintPrime()
  {
    System.out.println("\n------------------------ Print Prime ------------------------ ");
  
    for (int i = 1; i<= 20; i++)
    {
      if (CheckPrime(i)==1){
        System.out.println(i);
      }
    }

  }

  public static void main(String[] args)
  {
    // Scanner sc = new Scanner(System.in);

    AccQuestion as = new AccQuestion();

    as.FizzBuzz();
    as.factorsEven();
    as.CountFactors();
    as.IsPrime();
    as.PrintPrime();
  }
}

