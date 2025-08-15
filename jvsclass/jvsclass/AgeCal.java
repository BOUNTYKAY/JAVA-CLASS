import java.util.Scanner;

public class AgeCal {
  public static void main(String[] args) {
    // CALCULATE AGE BASED ON BIRTH YEAR
    // RESULT THEIR ACTUAL AGE

    Scanner Scanner = new Scanner(System.in);
    int birthYear;
    System.out.print("Enter your birthYear : ");
    birthYear = Scanner.nextInt();
    int result = 2025 - birthYear;
    System.out.println("You are currently " + result + " years old");
  }
}
