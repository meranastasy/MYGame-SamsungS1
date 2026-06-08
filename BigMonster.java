package demo.rva;

import java.util.Scanner;

public class BigMonster extends Monster {
    private int difficulty; // 1 - лёгкий, 2 - средний, 3 - сложный
    
    public BigMonster(int difficulty) {
        this.difficulty = difficulty;
    }
    
    @Override
    public boolean fight(Scanner scanner) {
        System.out.println("\n--- БОЛЬШОЙ МОНСТР ---");
        int a, b, correct;
        String operation = "";
        switch (difficulty) {
            case 1: // лёгкий: сложение до 100
                a = random.nextInt(100) + 1;
                b = random.nextInt(100) + 1;
                correct = a + b;
                operation = " + ";
                break;
            case 2: // средний: вычитание (результат ≥ 0)
                a = random.nextInt(100) + 1;
                b = random.nextInt(a + 1);
                correct = a - b;
                operation = " - ";
                break;
            case 3: // сложный: умножение 1..12
                a = random.nextInt(12) + 1;
                b = random.nextInt(12) + 1;
                correct = a * b;
                operation = " * ";
                break;
            default:
                a = 1; b = 1; correct = 2; operation = " + ";
        }
        System.out.print("Реши пример: " + a + operation + b + " = ");
        int answer = readInt(scanner);
        if (answer == correct) {
            System.out.println("Верно! Большой монстр побеждён.");
            return true;
        } else {
            System.out.println("Неверно! Ты теряешь жизнь.");
            return false;
        }
    }
}
