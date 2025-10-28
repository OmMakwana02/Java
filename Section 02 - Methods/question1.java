import java.util.*;
public class question1 {
  // WAJP to create a calculator class consisit of 3 methods (add 5 nos., sub 3 nos., mul 4 nos.)

  public static void add()
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 5 numbers to add:");
    int n1 = sc.nextInt(), n2 = sc.nextInt(), n3 = sc.nextInt(), n4 = sc.nextInt(), n5 = sc.nextInt();
    int sum = n1 + n2 + n3 + n4 + n5;
    System.out.println("Sum of 5 numbers: " + sum);
  }
  
  public static void sub()
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 3 numsers to subtract: ");
    int n1 = sc.nextInt(), n2 = sc.nextInt(), n3 = sc.nextInt();
    int diff = n1 - n2 - n3;
    System.out.println("Difference of 3 numbers: " + diff);
  }

  public static void mul()
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 4 numbers to multiply: ");
    int n1 = sc.nextInt(), n2 = sc.nextInt(), n3 = sc.nextInt(), n4 = sc.nextInt();
    int prod = n1 * n2 * n3 * n4;
    System.out.println("Product of 4 numbers: " + prod);
  }

  public static void main(String[] args)
  {
    add();
    sub();
    mul();
  }
}
