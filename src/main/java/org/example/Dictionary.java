package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public class Dictionary {

    //creating an instance since I made singleton class because no reason to have more than 1 Dictionary
    private static Dictionary instance;

    //HashSet for checking if spelled correctly
    private HashSet<String> wordsSet = new HashSet<>();
    //ArrayList for finding similar words or recommended words
    private ArrayList<String> wordsList = new ArrayList<>();

    //singleton private constructor
    private Dictionary(){

        declareWordsList();

    }

    //regular singleton getInstance method
    public static Dictionary getInstance(){
        if(instance == null){
            instance = new Dictionary();
        }
        return instance;
    }

    //populating the Set and List
    private void declareWordsList(){
        try (BufferedReader reader = new BufferedReader(
                new FileReader("words_alpha.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String word = line.trim().toLowerCase();//to lowercase just in case there is uppercase although I can check the file
                wordsSet.add(word);
                wordsList.add(word);
            }
            System.out.println("Loaded dictionary successfully.");

        } catch (IOException e) {
            throw new RuntimeException("Failed to load dictionary file", e);
        }
    }

    public boolean isWordCorrect(String word) {

        //Only calls the wordsSet because HashSet 0(1) instead of 0(n)
        return wordsSet.contains(word.toLowerCase());

    }

    public String recommendWord(String input) {

        String bestMatch = null;
        int bestDistance = Integer.MAX_VALUE;//max integer value so everything can be closer basically

        for (String dictWord : wordsList) {

            if (Math.abs(dictWord.length() - input.length()) > 5) {
                continue;   // basically skipping every word that differs in length by 5 or more characters
                            //that way we dont need to do the levenshtein distance check on EVERY word.
            }

            int dist = levenshteinDistance(input, dictWord);

            if (dist < bestDistance) {
                bestDistance = dist;
                bestMatch = dictWord;
            }
        }
        return bestMatch;
    }


    /*
        I had some help from Chat GPT with this method I can not lie
        I never even heard of a Levenshtein Distance Calculator until this project but they are super cool
        hope you don't mind that I admitted I needed some help with this part.
     */
    private int levenshteinDistance(String a, String b) {

        //make both strings lowercase bc spell checkers arent case sensitive
        a = a.toLowerCase();
        b = b.toLowerCase();


        //dist is a 2D array that compares the two words (add 1 to length for empty strings)
        int[][] dist = new int[a.length() + 1][b.length() + 1];

        //fills the first collumn
        for (int i = 0; i <= a.length(); i++)
            dist[i][0] = i;
        //fills the first row
        for (int j = 0; j <= b.length(); j++)
            dist[0][j] = j;

        //goes through the table cell by cell
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                //checks whether a and b characters match
                int cost = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;
                //get the minimal of the three ways add, subtract, or change
                dist[i][j] = Math.min(Math.min(
                        dist[i - 1][j] + 1,//delete a character
                        dist[i][j - 1] + 1),//insert a character
                        dist[i - 1][j - 1]//replace a character
                                + cost
                );
            }
        }
        return dist[a.length()][b.length()];
    }


}
