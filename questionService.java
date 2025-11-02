import java.util.Scanner;

public class questionService{
    String selection;
    Questions[] questions = new Questions[5]; // Initialize the array with 5 elements
    public questionService(){
        questions[0] = new Questions(1, "What is the largest planet in our solar system?", "Earth", "Mars", "Jupiter", "Saturn", "Jupiter");
        questions[1] = new Questions(2, "Which country is known as the 'Land of the Rising Sun'?", "China", "Japan", "South Korea", "Thailand", "Japan");
        questions[2] = new Questions(3, "What is the chemical symbol for gold?", "Au", "Ag", "Fe", "Pb", "Au");
        questions[3] = new Questions(4, "Who painted the Mona Lisa?", "Vincent van Gogh", "Pablo Picasso", "Leonardo da Vinci", "Claude Monet", "Leonardo da Vinci");
        questions[4] = new Questions(5, "Which ocean is the largest and deepest?", "Atlantic Ocean", "Indian Ocean", "Arctic Ocean", "Pacific Ocean", "Pacific Ocean");
            
    }

    String[] userAnswers = new String[5]; // Array to store user's answers
    public void displayQuestions(){
        int i = 0;
        Scanner sc = new Scanner(System.in);
        for (Questions q : questions) {
            System.out.println("Question " + q.getId() + ": " + q.getQuestion());
            System.out.println("1. " + q.getOpt1());
            System.out.println("2. " + q.getOpt2());
            System.out.println("3. " + q.getOpt3());
            System.out.println("4. " + q.getOpt4());
            System.out.println("------------------------------------");
            System.out.print("Your answer: ");
            userAnswers[i] = sc.nextLine(); // Store the user's answer
            if (userAnswers[i].equalsIgnoreCase(q.getAnswer())) {
                System.out.println("Correct!");
            } else {
                System.out.println("Incorrect! The correct answer is " + q.getAnswer());
            }
            System.out.println("------------------------------------"); 
            i++;
        }
        sc.close();
    }




    public void printScore(){
        int score  = 0;
        for (int i=0;i<questions.length;i++) {
            
            Questions q = questions[i];
            String expectedAnswer = q.getAnswer(); // Get the correct answer
            String actualAnswer = userAnswers[i]; // Get the user's answer for this question
            if (expectedAnswer.equalsIgnoreCase(actualAnswer)) {
                score++;
            }
        }
        System.out.println("Your score is " + score + " out of " + questions.length);
        
    }


}