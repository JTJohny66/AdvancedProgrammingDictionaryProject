package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Dictionary.getInstance();
        Scanner sc = new Scanner(System.in);
        boolean again = true;
        String line;

        while(again == true){

            System.out.println("Would you like to continue?\n'Yes' or 'No'");
            line =  sc.nextLine();

            if(line.equalsIgnoreCase("Yes")){

                System.out.println("Enter a word to check the Dictionary");
                line =  sc.nextLine();

                if(wordCheck(line)){
                    System.out.println("Your word is in the Dictionary\n_________________");
                }else{
                    System.out.println("Your word is not in the Dictionary\n________________\n");
                    System.out.println("Did you mean \""+similarWordCheck(line)+"\"?\n\n");
                }

            }else{
                again = false;
            }

        }
    }

    public static boolean wordCheck(String string){

        return Dictionary.getInstance().isWordCorrect(string);

    }

    public static  String similarWordCheck(String string){

        return Dictionary.getInstance().recommendWord(string);

    }
}
