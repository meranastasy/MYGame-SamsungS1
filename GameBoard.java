package demo.rva;

import java.util.Random;

public class GameBoard {
    private static final int SIZE = 5;
    private CellType[][] grid;
    private int heroRow, heroCol;
    private Random random = new Random();
    
    public GameBoard(int difficulty) {
        grid = new CellType[SIZE][SIZE];
        initGrid(difficulty);
    }
    
    private void initGrid(int difficulty) {
        // заполняем пустыми клетками
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = CellType.EMPTY;
            }
        }
        
        // замок на первой строке (случайный столбец)
        int castleCol = random.nextInt(SIZE);
        grid[0][castleCol] = CellType.CASTLE;
        
        // герой на последней строке (случайный столбец)
        heroRow = SIZE - 1;
        heroCol = random.nextInt(SIZE);
        
        // размещаем монстров: 2 маленьких и 2 больших
        int smallCount = 0, bigCount = 0;
        while (smallCount < 2 || bigCount < 2) {
            int row = random.nextInt(SIZE);
            int col = random.nextInt(SIZE);
            // не ставим на замок и на стартовую позицию героя
            if (grid[row][col] == CellType.EMPTY && !(row == heroRow && col == heroCol)) {
                if (smallCount < 2) {
                    grid[row][col] = CellType.SMALL_MONSTER;
                    smallCount++;
                } else if (bigCount < 2) {
                    grid[row][col] = CellType.BIG_MONSTER;
                    bigCount++;
                }
            }
        }
    }
    
    // проверка возможности хода
    public boolean isValidMove(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) return false;
        int deltaRow = Math.abs(row - heroRow);
        int deltaCol = Math.abs(col - heroCol);
        return (deltaRow + deltaCol) == 1;
    }
    
    // получить тип клетки по координатам
    public CellType getCellType(int row, int col) {
        return grid[row][col];
    }
    
    // установить тип клетки (например, удалить монстра)
    public void setCellType(int row, int col, CellType type) {
        grid[row][col] = type;
    }
    
    // переместить героя
    public void moveHero(int row, int col) {
        this.heroRow = row;
        this.heroCol = col;
    }
    
    // получить позицию героя
    public int getHeroRow() { return heroRow; }
    public int getHeroCol() { return heroCol; }
    
    // проверка, достиг ли герой замка
    public boolean isCastleReached() {
        return grid[heroRow][heroCol] == CellType.CASTLE;
    }
    
    // вывод игрового поля
    public void printGrid() {
        System.out.println("\nТекущее поле (1-5 по строкам и столбцам):");
        System.out.print("   ");
        for (int i = 1; i <= SIZE; i++) System.out.print(i + "  ");
        System.out.println();
        for (int i = 0; i < SIZE; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < SIZE; j++) {
                if (i == heroRow && j == heroCol) {
                    System.out.print(" Гг");
                } else {
                    switch (grid[i][j]) {
                        case CASTLE:
                            System.out.print(" З ");
                            break;
                        case SMALL_MONSTER:
                            System.out.print("Мм");
                            break;
                        case BIG_MONSTER:
                            System.out.print("Мб");
                            break;
                        default:
                            System.out.print(" . ");
                            break;
                    }
                }
                System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println("Легенда: Гг - ты, З - замок, Мм - маленький монстр, Мб - большой монстр, . - пусто");
    }
}
