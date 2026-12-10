package bt_oop2;

public class Main {
    public static void main(String[] args) {
        StudentGrade sg = new StudentGrade("An");
        System.out.println(sg.updateScore(49) + " - Dat: " + sg.isPassed());
        System.out.println(sg.updateScore(50) + " - Dat: " + sg.isPassed());
        System.out.println(sg.updateScore(105) + " - Diem: " + sg.getScore());
    }
}