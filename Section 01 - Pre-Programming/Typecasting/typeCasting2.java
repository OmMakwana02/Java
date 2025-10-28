public class typeCasting2 {
  public static void main(String[] args)
  {
    byte b = 10;
    short sh = b; // Implicit typecasting from byte to short
    int i = sh; // Implicit typecasting from short to int
    long l = i; // Implicit typecasting from int to long

    System.out.println("Original Var b: " + b);
    System.out.println("Implicitly casted byte to short: " + sh);
    System.out.println("Implicitly casted byte to int: " + i);
    System.out.println("Implicitly casted byte to long: " + l);
    
    float f = l;
    double d = f;
    
    System.out.println("Implicitly casted long to float: " + f);
    System.out.println("Implicitly casted long to double: " + d);
    
    char ch = 'B';
    byte b1 = (byte)ch; // Explicit typecasting from char to byte
    short sh1 = (short)b1;
    int i1 = (int)ch;
    long l1 = (long)ch;
    float f1 = (float)ch;
    double d1 = (double)ch;
    
    System.out.println("Original Var ch: " + ch);
    System.out.println("Explicitly casted char to byte: " + b1);
    System.out.println("Explicitly casted byte to short: " + sh1);
    System.out.println("Explicitly casted char to int: " + i1);
    System.out.println("Explicitly casted char to long: " + l1);
    System.out.println("Explicitly casted char to float: " + f1);
    System.out.println("Explicitly casted char to double: " + d1);

  }
}
