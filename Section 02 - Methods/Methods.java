class Methods{

  public static void methodA(int n)
  {
    System.out.println("Method A Start");
    
    if (n <= 10)
    {
      System.out.println("n: " + n);
      methodA(n++); // recursive statement.
    }
     // recursive statement.
    System.out.println("Method A End");
  }

  public static void methodb(char ch)
  {
    System.out.println("Method A Start");
    
    if (ch >= 'A')
    {
      System.out.println(ch);
      methodb(ch--); // recursive statement.
    }
     // recursive statement.
    System.out.println("Method B End");
  }
  public static void methodc(int n)
  {
    
    if (n >= 20)
    {
      if (n % 2 == 0){
        System.out.println("n: " + n);
        methodc(n--); // recursive statement.
      }
      else n--;
    }
     // recursive statement.

  }

  public static void main(String[] args)
  {
    // method calling itself is called method recurssion.
    // during method recurssion we can get StackOverflowError.
    System.out.println("Main Start");
    // methodA(1);
    // methodb('M');
    methodc(100);
    System.out.println("Main End");
  }
}

// print Char from M to A without using any loop. 
// write a jp to print even numbers from 100 to 20 without using any loop.