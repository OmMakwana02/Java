class typeCasting
{
  public static void main(String[] args)
  {
    byte b = 10;
    int i = b; // Implicit typecasting from byte to int
    System.out.println("Implicitly casted byte to int: " + i + "\n");

    int j = 25774;
    byte c = (byte)j; // Explicit typecasting from int to byte
    System.out.println("Explicitly casted int to byte: " + c + "\n");
  }
}