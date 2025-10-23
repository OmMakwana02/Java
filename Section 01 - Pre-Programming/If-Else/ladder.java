import java.util.*;

public class ladder {

  void divi(){
    Scanner sc =new Scanner(System.in); 
    System.out.print("Enter a no.: ");
    int a = sc.nextInt(); 
    if (a%3 == 0 && a%5==0){
      System.out.println("No. " +a+ " is divisible by 3 and 5.");
    }
    else if (a%3 == 0){
      System.out.println("No. " +a+ " is divisible by 3 only.");
    }
    else if (a%5 == 0){
      System.out.println("No. " +a+ " is divisible by 5 only.");
    }
    else{
      System.out.println("No. " +a+ " is not divisible by 5 and 5.");
    }
  }
  
  void marks(){
    Scanner sc =new Scanner(System.in); 
    System.out.print("Enter a no.: ");
    int a = sc.nextInt(); 
    if (a>=90 && a<=100){
      System.out.println("Grade A+");
    }
    else if (a>=80 && a<=89){
      System.out.println("Grade A.");
    }
    else if (a>=80 && a<=89){
      System.out.println("Grde B+.");
    }
    else if (a>=80 && a<=89){
      System.out.println("Grade B.");
    }
    else if (a>=70 && a<=79){
      System.out.println("Grade C.");
    }
    else if (a>=60 && a<=69){
      System.out.println("No. " +a+ " is divisible by 3 only.");
    }
    else if (a>=50 && a<=59){
      System.out.println("No. " +a+ " is divisible by 3 only.");
    }
    else if (a>=40 && a<=49){
      System.out.println("Grade D.");
    }
    else if (a>=30 && a<=39){
      System.out.println("Grade E.");
    }
    else if (a>=0 && a<=34){
      System.out.println("Grade F.");
    }
  }

  void checkin(){
    // Scanner sc =new Scanner(System.in); 
    // System.out.print("Enter a no.: ");
    // int a = sc.nextInt(); 
    char b = 'A';
    if (b>= 'A' && b<= 'Z'){
      if(b != 'A' && b != 'E' && b != 'I' && b != 'O' && b != 'U'){
        System.out.println(b+" is a Consonent.");
      }else{
        System.out.println(b+" is a Vowel.");
      }
    }
  }

// Write a j program to check if a given char is a upercase vowel or consonant, lower case vowel or consonent, number, spl char. 
  public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);  
    ladder ld = new ladder();

    ld.divi();

    ld.marks();
    
    ld.checkin();
  }
}
