package project;

import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Game {
    private static final Charset consoleCharset = (System.console() != null)
            ? System.console().charset()
            : StandardCharsets.UTF_8;
    private static final PrintStream out = new PrintStream(System.out, true, consoleCharset);
    private static final Scanner scanner = new Scanner(System.in, consoleCharset);

    static Node root = new Node.Question(
            "это животное живёт на суше",
            new Node.Animal("кот"),
            new Node.Animal("кит")
    );

    static void main() {
        out.println("загадай животное, а я попробую угадать...");
        do {
            root = play(root);
        } while (ask("продолжим игру? ").equals("да"));
    }

    private static Node play(Node node) {
        return switch (node) {
            case Node.Question q -> {
                if (ask(q.question() + "? ").equals("да")) {
                    yield new Node.Question(q.question(), play(q.yes()), q.no());
                } else {
                    yield new Node.Question(q.question(), q.yes(), play(q.no()));
                }
            }
            case Node.Animal a -> {
                if (ask("это был " + a.name() + "? ").equals("да")) {
                    out.println("я победил!");
                    yield a;
                } else {
                    yield learnNewAnimal(a);
                }
            }
        };
    }

    private static Node learnNewAnimal(Node.Animal oldAnimal) {
        String newAnimal = ask("кого ты загадал? ");
        String trait = ask("чем \"" + newAnimal + "\" отличается от \"" + oldAnimal.name() + "\"? ");
        out.println("хорошо, я запомнил!");
        return new Node.Question(
                trait,
                new Node.Animal(newAnimal),
                oldAnimal
        );
    }

    private static String ask(String message) {
        out.print(message);
        out.flush();
        if (scanner.hasNextLine()) {
            return scanner.nextLine().trim().toLowerCase();
        }
        return "нет";
    }
}

