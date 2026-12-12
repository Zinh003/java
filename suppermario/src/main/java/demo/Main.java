package demo;
import java.util.Scanner;
import demo.models.Character;
public class Main {
    public static void main(String[] args) {
        System.out.println("Start game");
        int action = 0;
        Character character = new Character("Mario", 100, 50);
        while (true) {
            Scanner scanner = new Scanner(System.in);
            action = scanner.nextInt();
            switch (action) {
                case 1:
                    character.move();
                    break;
                case 2:
                    character.jump();
                    break;
                case 3:
                    character.attack();
                    break;
                default:
                    System.out.println("Invalid action");
            }
            
        }
    }
}