class WhileLoop {
  public static void main(String[] args)
  { 
    // 1. 123 to 128
    int a = 123;
    System.out.println("-------------------- 123 to 128 --------------------");
    while(a <= 128)
    {
      System.out.println(a);
      a++;
    }
    // 2. -123 to -128
    int b = -123;
    System.out.println("-------------------- -123 to -128 --------------------");
    while(b >= -128)
    {
      System.out.println(b);
      b--;
    }
    // 3. 'A' to 'M'
    char c = 'A';
    System.out.println("-------------------- 'A' to 'M' --------------------");
    while(c <= 'M')
    {
      System.out.println(c);
      c++;
    }
    // 4. 5 to -5
    int d = 5;
    System.out.println("-------------------- 5 to -5 --------------------");
    while(d >= -5)
    {
      System.out.println(d);
      d--; 
    }
    // 5. 10 to -1
    int e = 10;
    System.out.println("-------------------- 10 to -1 --------------------");
    while(e >= -1)
    {
      System.out.println(e);
      e--; 
    }
    // 'A' to 'M'
    char f = 'A';
    System.out.println("-------------------- 'A' to 'M' Using Do While --------------------");
    do{
      System.out.println(f);
      f++;
    }
    while(f <= 'M');

    // Q to D
    char g = 'Q';
    System.out.println("-------------------- 'Q' to 'D' Using Do While --------------------");
    do{
      System.out.println(g);
      g--;
    }
    while(g >= 'D');
    // -1234 to -1239
    int h = -1234;
    System.out.println("-------------------- -1234 to -1239 Using Do While --------------------");
    do { 
        System.out.println(h);
        h--;
    } while (h >= -1239);
    // 1111 to 1101
    int i = 1111;
    System.out.println("-------------------- 1111 to 1101 Using Do While --------------------");
    do { 
        System.out.println(i);
        i--;
    } while (i >= 1101);

    System.out.println("------------------------- For Loop -------------------------");
    // 1212 to 1221
    for(int j = 1212; j <= 1221; j++)
    {
      System.out.println(j);
    }
    // -1221 to -1212
    for(int k=-1221; k <= -1212; i++)
    {
      System.out.println(i);
    }
    // 'X' to 'M'
    for(char l='X'; l >= 'M'; l--)
    {
      System.out.println(l);
    }
    // 0 to -10
    for(int m=0; m >= -10; m--)
    {
      System.out.println(m);
    }
    // -5 to 5
    for(int n=-5; n <= 5; n++)
    {
      System.out.println(n);
    }
    // Write a java program 
  }
}
