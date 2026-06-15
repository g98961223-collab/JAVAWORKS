import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Questions
        String[] questions = {
            "1. What is the size of int in Java?\nA) 2 bytes\nB) 4 bytes\nC) 8 bytes\nD) Depends",
            "2. Which keyword is used for inheritance?\nA) implement\nB) extends\nC) inherit\nD) super",
            "3. What is JVM?\nA) Java Variable Machine\nB) Java Virtual Machine\nC) Java Verified Machine\nD) None",
            "4. Which loop runs at least once?\nA) for\nB) while\nC) do-while\nD) none",
            "5. What is default value of boolean?\nA) true\nB) false\nC) null\nD) 0"
        };

        // Correct answers
        char[] answers = {'B', 'B', 'B', 'C', 'B'};

        int score = 0;

        System.out.println("===== JAVA QUIZ TEST =====");

        // Loop through questions
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = sc.next().toUpperCase().charAt(0);

            if (userAnswer == answers[i]) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + answers[i] + "\n");
            }
        }

        // Final result
        System.out.println("===== RESULT =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        double percentage = (score * 100.0) / questions.length;
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Grade: A");
        } else if (percentage >= 60) {
            System.out.println("Grade: B");
        } else if (percentage >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }

        sc.close();
    }
}
