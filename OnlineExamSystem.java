import java.util.Scanner;

public class OnlineExamSystem {

    static String username = "admin";
    static String password = "1234";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ONLINE EXAMINATION SYSTEM =====");

        // LOGIN
        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if(user.equals(username) && pass.equals(password)) {

            System.out.println("\nLogin Successful!");

            // UPDATE PASSWORD
            System.out.print("\nDo you want to change password? (yes/no): ");
            String choice = sc.nextLine();

            if(choice.equalsIgnoreCase("yes")) {

                System.out.print("Enter New Password: ");
                password = sc.nextLine();

                System.out.println("Password Updated Successfully!");
            }

            // QUESTIONS
            String[] questions = {
                "1. Java is a ?",
                "2. HTML stands for ?",
                "3. Which is not a programming language?"
            };

            String[][] options = {
                {"A. Language", "B. Database", "C. Operating System", "D. Browser"},
                {"A. Hyper Text Markup Language", "B. High Tool Machine Language", "C. Home Text Language", "D. None"},
                {"A. Java", "B. Python", "C. Windows", "D. C++"}
            };

            char[] answers = {'A', 'A', 'C'};

            int score = 0;

            System.out.println("\n===== EXAM STARTED =====");
            System.out.println("You have 1 minute.\n");

            long startTime = System.currentTimeMillis();
            long endTime = startTime + 60000;

            for(int i = 0; i < questions.length; i++) {

                if(System.currentTimeMillis() > endTime) {
                    System.out.println("\nTime Up! Auto Submitting...");
                    break;
                }

                System.out.println(questions[i]);

                for(String option : options[i]) {
                    System.out.println(option);
                }

                System.out.print("Enter Answer: ");
                char userAnswer = sc.next().charAt(0);

                if(Character.toUpperCase(userAnswer) == answers[i]) {
                    score++;
                }

                System.out.println();
            }

            // RESULT
            System.out.println("===== EXAM FINISHED =====");
            System.out.println("Your Score: " + score + "/" + questions.length);

            // LOGOUT
            System.out.println("\nLogged Out Successfully.");

        } else {

            System.out.println("Invalid Username or Password.");
        }

        sc.close();
    }
}