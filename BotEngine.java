package project;

public class BotEngine {

    FAQManager faq = new FAQManager();
    NLPProcessor nlp = new NLPProcessor();

    public String getResponse(String userInput){

        userInput = nlp.process(userInput);

        String[] words = userInput.split(" ");

        for(String word : words){

            if(faq.containsKeyword(word)){
                return faq.getAnswer(word);
            }
        }

        if(userInput.contains("hello")
                || userInput.contains("hi")){
            return "Hello! How can I help you?";
        }

        if(userInput.contains("bye")){
            return "Goodbye!";
        }

        return "Sorry, I don't know the answer.";
    }
}