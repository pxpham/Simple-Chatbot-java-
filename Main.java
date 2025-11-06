package org.example;
import java.util.Random;
import java.util.Scanner; //make sure to add this line or Java will not be able to run your app

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //Scanner to scan for user's input
        //Little introduction
        System.out.print("Hello, my name is Dale! I am a chatbot. What is your name? ");

        String input =sc.nextLine(); //Reads user input
        String name = input; //saves the name of the user
        
        //Chat Bot output
        System.out.println("Hey " + input + ", it's nice to meet you!");
        System.out.println("How can I help you? "); //First message

        //Make bot talk to user until they say bye
        while (!input.contains("bye") && !input.contains("Bye")){
            input =sc.nextLine();
            if(input.toLowerCase().contains("bye")) //checks if user said bye in their response
                break;
            System.out.println(getResponse(input));
            System.out.println("Is there anything else you want to share? ");
        }
        System.out.println("Goodbye " + name + "!");
    }

    public static String getResponse(String input) {
        //Array of strings for bad mood
        String[] unhappyKeywords = {"sad", "bad", "angry", "upset", "tired", "not happy", "unhappy", "anxious"};
        //Array of strings for good mood
        String[] happyKeywords = {"happy", "good", "great", "awesome", "amazing", "fantastic"};
        String output = "";

        //For each loop to iterate through keywords in good mood and bad mood array
        for (String keyword : unhappyKeywords) {
            if (input.contains(keyword)) {
                output = "I'm sorry you feel " + keyword + "." + generateSadResponses();
                return output;
            }
        }
        for (String keyword : happyKeywords) {
            if (input.contains(keyword)) {
                output = "I am glad you feel " + keyword + ". " + generateHappyResponses();
                return output;
            }
        }
        return " I don't think I understand what do you mean";
    }

    public static String generateSadResponses() {
        String[] unhappyResponses = {
                "I'm here if you want to talk.",
                "That sounds tough. Remember, you're not alone.",
                "Things will get better, I promise.",
                "It's okay to feel down sometimes. I'm listening.",
                "Take your time, and know that I care.",
                "I'm here to support you anytime.",
                "You're stronger than you think.",
                "If you want to share more, I'm here.",
                "Hang in there! Better days are ahead.",
                "Don't hesitate to tell me what's bothering you."//index 9
        };
        Random randomGenerator = new Random(); //Random class import
        int index = randomGenerator.nextInt(unhappyResponses.length); //uses Random class to generate a response
        return unhappyResponses[index];
    }

    public static String generateHappyResponses() {
        String[] happyResponses = {
                "That's wonderful to hear! Keep shining bright!",
                "I'm so glad you're feeling good!",
                "Awesome! Your positivity is contagious!",
                "Yay! That makes me happy too!",
                "Great vibes! Let's keep the good energy going!",
                "Fantastic! You're doing amazing!",
                "Love hearing that! Keep up the great mood!",
                "Sounds like a perfect day!",
                "Keep smiling, it looks great on you!",
                "Happiness suits you well!"
        };
        Random randomGenerator = new Random();
        int index = randomGenerator.nextInt(happyResponses.length);
        return happyResponses[index];
    }
}
