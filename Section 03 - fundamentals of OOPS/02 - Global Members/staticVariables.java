class staticVariables
{
  // class area or global area
  static int a;
  static byte b;
  static short sh;
  static long l;
  static float f;
  static double d;
  static char ch;
  static boolean bool;
  static String st;
  // static String a; This will give error. Bcoz we cannot have 2 or more vars with same name under a global area.
  
  public static void main(String[] args)
  {
    System.out.println("Mian Start");
    System.out.println(a);
    System.out.println(b);
    System.out.println(sh);
    System.out.println(l);
    System.out.println(f);
    System.out.println(d);
    System.out.println(ch);
    System.out.println(bool);
    System.out.println(st);
    System.out.println("Main End");
  }
}