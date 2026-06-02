package project;


public class NLPProcessor {

    public String process(String input){

        input = input.toLowerCase();

        input = input.replaceAll("[^a-zA-Z0-9 ]", "");

        input = input.trim();

        return input;
    }
}