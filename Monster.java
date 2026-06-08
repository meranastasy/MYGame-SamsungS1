package demo.rva;

import java.util.Random;
import java.util.Scanner;

public class Monster {
    protected Random random = new Random();
    
    // битва с маленьким монстром (сложение 1..20)
    public boolean fight(Scanner scanner) {
        System.out.println("\n--- Маленький монстр ---");
        int a = random.nextInt(20) + 1;
        int b = random.nextInt(20) + 1;
        int correct = a + b;
        System.out.print("Реши пример: " + a + " + " + b + " = ");
        int answer = readInt(scanner);
        if (answer == correct) {
            System.out.println("Верно! Монстр исчез.");
            return true;
        } else {
            System.out.println("Неверно! Ты теряешь жизнь.");
            return false;
        }
    }
    
    protected int readInt(Scanner scanner) {
        while (true) {
            try {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } catch (Exception e) {
                System.out.print("Ошибка! Введи число: ");
                scanner.nextLine();
            }
        }
    }
}