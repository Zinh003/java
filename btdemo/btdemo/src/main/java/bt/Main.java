package bt;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tinh dien tich 5 hinh vuong");
        Square[] squares = new Square[5];
        squares[0] = new Square(5);
        squares[1] = new Square(10);
        squares[2] = new Square(15);
        squares[3] = new Square(20);
        squares[4] = new Square(25);

        for (int i = 0; i < squares.length; i++) {
            System.out.println("Dien tich hinh vuong thu " + (i + 1) + " la: " + squares[i].area());
        }

        List<Square> squareList = new ArrayList<>();
        squareList.add(new Square(5));
        squareList.add(new Square(10));
        squareList.add(new Square(15));
        squareList.add(new Square(20));
        squareList.add(new Square(25));

        for (int i = 0; i < squareList.size(); i++) {
            System.out.println("(List)Dien tich hinh vuong thu " + (i + 1) + " la: " + squareList.get(i).area());
        }
    }
}