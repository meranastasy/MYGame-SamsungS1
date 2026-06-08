package demo.rva;

import java.util.Scanner;

public class Main {
    private static final int START_LIVES = 3;
    private static int lives;
    private static int difficulty;
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Игра: Доберись до замка ===");
        System.out.println("У тебя 3 жизни. Монстры задают примеры. Ошибаешься — теряешь жизнь.");
        System.out.println("Замок на верхней строке. Герой внизу.");
        System.out.println("Вводи координаты строки и столбца (от 1 до 5). Ходить можно только на 1 клетку (вверх/вниз/влево/вправо).\n");
        
        chooseDifficulty();
        GameBoard board = new GameBoard(difficulty);
        lives = START_LIVES;
        
        while (lives > 0 && !board.isCastleReached()) {
            board.printGrid();
            System.out.println("Жизней: " + lives);
            System.out.print("Куда идти? Введите строку и столбец (через пробел): ");
            int targetRow, targetCol;
            try {
                targetRow = scanner.nextInt() - 1;
                targetCol = scanner.nextInt() - 1;
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Ошибка! Введите два числа через пробел.");
                scanner.nextLine();
                continue;
            }
            
            if (!board.isValidMove(targetRow, targetCol)) {
                System.out.println("Нельзя туда пойти! Только на соседнюю клетку (не по диагонали) и в пределах поля.");
                continue;
            }
            
            CellType cell = board.getCellType(targetRow, targetCol);
            if (cell == CellType.CASTLE) {
                board.moveHero(targetRow, targetCol);
                board.printGrid();
                System.out.println("Поздравляю! Ты добрался до замка и победил!");
                return;
            } else if (cell == CellType.SMALL_MONSTER) {
                Monster smallMonster = new Monster();
                boolean success = smallMonster.fight(scanner);
                if (success) {
                    board.setCellType(targetRow, targetCol, CellType.EMPTY);
                    board.moveHero(targetRow, targetCol);
                    System.out.println("Монстр побеждён! Ты занял его клетку.");
                } else {
                    lives--;
                    System.out.println("Осталось жизней: " + lives);
                    if (lives == 0) {
                        System.out.println("Ты погиб... Игра окончена.");
                        return;
                    }
                }
            } else if (cell == CellType.BIG_MONSTER) {
                BigMonster bigMonster = new BigMonster(difficulty);
                boolean success = bigMonster.fight(scanner);
                if (success) {
                    board.setCellType(targetRow, targetCol, CellType.EMPTY);
                    board.moveHero(targetRow, targetCol);
                    System.out.println("Большой монстр повержен!");
                } else {
                    lives--;
                    System.out.println("Осталось жизней: " + lives);
                    if (lives == 0) {
                        System.out.println("Ты погиб... Игра окончена.");
                        return;
                    }
                }
            } else { // пустая клетка
                board.moveHero(targetRow, targetCol);
                System.out.println("Ты перешёл на пустую клетку.");
            }
        }
        
        if (lives <= 0) {
            System.out.println("Игра проиграна. Повезёт в следующий раз!");
        }
    }
    
    private static void chooseDifficulty() {
        System.out.println("Выбери уровень сложности:");
        System.out.println("1 - Лёгкий (большой монстр: сложение)");
        System.out.println("2 - Средний (большой монстр: вычитание)");
        System.out.println("3 - Сложный (большой монстр: умножение)");
        System.out.print("Твой выбор: ");
        try {
            difficulty = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            difficulty = 1;
            scanner.nextLine();
        }
        if (difficulty < 1 || difficulty > 3) difficulty = 1;
        System.out.println("Начинаем игру!\n");
    }
}