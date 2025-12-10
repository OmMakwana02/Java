import java.util.*;
class question2{
  // WAJP to create a calculator class consisit of 3 methods (divide 2 nos., sub 5 nos., mul 4 nos.)
  public static float div(float a, float b)
  {
    return a / b;
  }
  
  public static int sub(int a, int b, int c, int d, int e)
  {
    return a - b - c - d - e;
  }

  public static float mul(float a, float b, float c, float d)
  {
    return a * b * c * d;
  }

  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);

    System.out.println("Performing division...\n Enter 2 numbers:");
    float num1 = sc.nextFloat();
    float num2 = sc.nextFloat();
    float res = div(num1, num2);
    System.out.println("Result of division: " + res);

    System.out.println("Performing subtraction...\n Enter 5 numbers:");
    int sub1 = sc.nextInt();
    int sub2 = sc.nextInt();
    int sub3 = sc.nextInt();
    int sub4 = sc.nextInt();
    int sub5 = sc.nextInt();
    int subres = sub(sub1, sub2, sub3, sub4, sub5);
    System.out.println("Result of Subtraction: " + subres);

    System.out.println("Performing Muiltipication...\n Enter 4 numbers:");
    float mul1 = sc.nextFloat();
    float mul2 = sc.nextFloat();
    float mul3 = sc.nextFloat();
    float mul4 = sc.nextFloat();
    float mulres = mul(mul1, mul2, mul3, mul4);
    System.out.println("Result of Multiplication: " + mulres);
  }
}