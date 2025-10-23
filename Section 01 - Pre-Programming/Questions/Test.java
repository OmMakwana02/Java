import java.util.*;
public class Test {
  
  void Q1()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter an Alphabet: ");
    char ch = sc.next().charAt(0);
    if ('A' <= ch && ch <= 'Z')
    {
      if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
      {
        System.out.println(ch + " is a Uppercase Vowel.");
        int a = 10;
        do { 
          System.out.println(a);
          a++;
        } while ( a <= 20 );   
      }else{
        System.out.println(ch + " is a Uppercase Consonant.");
        for(int j=25; j>=15; j-- )
        {
          System.out.println(j);
        }
      }
    }else if ('a' <= ch && ch <= 'z')
    {
      if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
      {
        System.out.println(ch + " is a Lowercase Vowel.");
        int b = -10;
        while ( b >= -20 )
        {
          System.out.println(b);
          b--;
        }
      }else{
        System.out.println(ch + " is a Lowercase Consonant.");
        for(int k=-25; k<=-15; k++ )
        {
          System.out.println(k);
        }
      }
    }
  }
  void Q2()
  {
    System.out.println("---------------------Syntax Of Switch Case---------------------\n");
    System.out.println("switch(expression) \n{ \n \tcase constant1: \n \t\t// code to be executed; \n \t\tbreak; \n \tcase constant2: \n \t\t// code to be executed; \n \t\tbreak; \n \t. \n\t. \n\t. \n \tdefault: \n \t\t// code to be executed if all cases are not matched; \n}");
  }

  void Q3()
  {
    System.out.println("---------------------Syntax of Do While Loop---------------------\n");
    System.out.println("do { \n \t// code to be executed; \n} while (condition);");
  }

  void Q4()
  {
    System.out.println("---------------------List of Keywords in Java---------------------\n");
    System.out.println(" public, private, protected, class, interface, extends, implements, this, super, new, byte, short, int, long, float, double, char, boolean, if, else, switch, case, default, for, while, do, break, continue, return, try, catch, finally, throw, throws, static, final, abstract, synchronized, volatile, transient, native, strictfp, instanceof, package, import, void, true, false, null, enum, assert \n");
    
  }

  void Q5()
  {
    System.out.println("No.s Divisible by 7:");
    for(int i = 1; i <= 70; i++)
    {
      if (i%7 == 0)
      {
        System.out.println(i);
      }
    }
  }

  void Q6()
  {
    System.out.println("List of Even No.s:");
    for (int i=50; i>=30; i--)
    {
      if (i%2 == 0)
      {
        System.out.println(i);
      }
    }
  }

  void Q7()
  {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a Number: ");
    int n = sc.nextInt();
    if (n%4 == 0)
      System.out.println("Number "+ n + " is Divisible by 4.");
    else
      System.out.println("Number "+ n + " is Not Divisible by 4.");    
  }

  void Q8()
  {
    int a = 10;
    int b = a++ + 10 - --a;
    int c = b-- - 10 + a++ - b;
    a = c-- + c - ++c;

    System.out.println("a = " + a);
    System.out.println("b = " + b);
    System.out.println("c = " + c);
  }
  void Q9()
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter an Alphabet: ");
    char ch = sc.next().charAt(0);

    System.out.println(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ? ch + " is a vowel." : ch + " is a consonant.");
  }

  // Print capital consonents form X to D
  void Q10()
  {
    System.out.println("---------------------Consonents from X to D---------------------\n");
    for (char ch = 'X'; ch >= 'D'; ch--)
    {
      if (!(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'))
      {
        System.out.println(ch);
      }
    }
  }

  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    // System.out.print("Enter an Alphabet: ");
    Test obj = new Test();

    obj.Q1();
    obj.Q2();
    obj.Q3();
    obj.Q4();
    obj.Q5();
    obj.Q6();
    obj.Q7();
    obj.Q8();
    obj.Q9();
    obj.Q10();

  }
}
