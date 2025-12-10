import java.util.*;
class arrayQ
{
  int[] accept(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size of array: ");
    int size = sc.nextInt();
    int[] arr = new int[size];

    System.out.println("Enter the elements of array: ");
    for(int i=0; i<size; i++){
      arr[i] = sc.nextInt();
    }
    return arr;
  }

  public static void main(String[] args) {
    arrayQ obj = new arrayQ();
    int[] ans;
    ans = obj.accept();
    System.out.println("-------------------------------------------------------");
    System.out.println("Array elements are: ");

    for(int i=0; i<ans.length; i++){
      System.out.println(ans[i]);
    }
  }
}