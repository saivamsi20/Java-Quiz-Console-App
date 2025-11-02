

public class Main {
	public static void main(String[] args) {
        questionService service =  new questionService(); // Pass the scanner to the service
        service.displayQuestions();
        service.printScore();
    }
}
