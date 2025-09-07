package org.mavenexample;
import com.github.ricksbrown.cowsay.Cowsay;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        // printing the args
        System.out.println("Printing out the user input (before Cowsay formatting)");
        for (String arg : args) {
            System.out.println(arg);
        }

        System.out.println();

        System.out.println("Printing input in Cowsay: " );

        // args will pull in whatever is in the terminal!
        String result = Cowsay.say(args);
        System.out.println(result);
    }
}