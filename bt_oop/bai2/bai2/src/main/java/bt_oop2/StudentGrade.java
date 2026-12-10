package bt_oop2;

public class StudentGrade {
    private String name;
    private int score = 0;

    public StudentGrade(String name) {
        this.name = name;
    }

    public boolean updateScore(int value) {
        if (value < 0 || value > 100) {
            return false;
        }
        this.score = value;
        return true;
    }

    public int getScore() {
        return score;
    }

    public boolean isPassed() {
        return score >= 50;
    }
}