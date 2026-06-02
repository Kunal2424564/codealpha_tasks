package project;

import java.io.*;
import java.util.HashMap;

public class FAQManager {

    HashMap<String, String> knowledgeBase = new HashMap<>();

    public FAQManager() {
        loadFAQs();
    }

    public void loadFAQs() {

        try {
            BufferedReader br =
                    new BufferedReader(new FileReader("src/project/faq.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("=");

                if (parts.length == 2) {
                    knowledgeBase.put(
                            parts[0].toLowerCase(),
                            parts[1]
                    );
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public String getAnswer(String keyword) {
        return knowledgeBase.get(keyword);
    }

    public boolean containsKeyword(String keyword) {
        return knowledgeBase.containsKey(keyword);
    }
}
