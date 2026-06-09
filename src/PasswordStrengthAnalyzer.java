import java.util.Scanner;
import java.util.regex.Pattern;

public class PasswordStrengthAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        int score = 0;

        if(password.length() >= 8)
            score++;

        if(Pattern.compile("[A-Z]").matcher(password).find())
            score++;

        if(Pattern.compile("[a-z]").matcher(password).find())
            score++;

        if(Pattern.compile("[0-9]").matcher(password).find())
            score++;

        if(Pattern.compile("[^A-Za-z0-9]").matcher(password).find())
            score++;

        System.out.println("\nPassword Strength:");

        if(score <= 2)
            System.out.println("Weak");
        else if(score == 3)
            System.out.println("Medium");
        else if(score == 4)
            System.out.println("Strong");
        else
            System.out.println("Very Strong");

        System.out.println("\nSuggestions:");

        if(password.length() < 8)
            System.out.println("- Increase password length");

        if(!Pattern.compile("[A-Z]").matcher(password).find())
            System.out.println("- Add uppercase letters");

        if(!Pattern.compile("[a-z]").matcher(password).find())
            System.out.println("- Add lowercase letters");

        if(!Pattern.compile("[0-9]").matcher(password).find())
            System.out.println("- Add numbers");

        if(!Pattern.compile("[^A-Za-z0-9]").matcher(password).find())
            System.out.println("- Add special characters");

        sc.close();
    }
}