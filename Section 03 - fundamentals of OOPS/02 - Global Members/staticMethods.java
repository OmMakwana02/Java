public class staticMethods {
  
  static int a = 10; // static variable

  public static void display() {
    // static context
    System.out.println("Display On");
    System.out.println("Printing a: (This will print static variable. Since local variable is not declared yet)"+ a); // This will print static variable. Since local variable is not declared yet.
    int a = 20; // local variable
    System.out.println(a); // This will print local variable. Bcoz local variable has more priority than static variable int the same method.

    // So now if we want to print the static variable 'a' inside this method, we can do it by using the class name. This is call referenceing.
    // Syntax: ClassName.variableName
    System.out.println(staticMethods.a); // This will print static variable 'a' using class name.

    System.out.println("Display Off");
  }
  public static void main(String[] args) {
    System.out.println("Main Start");
    System.out.println(a); // accessing static variable
    display(); // calling static method
    System.out.println("Main End");
  }
}

// whenever we have 