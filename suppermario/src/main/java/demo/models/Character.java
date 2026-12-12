package demo.models;

public class Character {
    private String charactername;
    private int characterhealth;
    private int characterpower;

    public Character() {
    }
    public Character(String charactername, int characterhealth, int characterpower) {
        this.charactername = charactername;
        this.characterhealth = characterhealth;
        this.characterpower = characterpower;
    }
    public String getCharactername() {
        return charactername;
    }
    public void setCharactername(String charactername) {
        this.charactername = charactername;
    }
    public int getCharacterhealth() {
        return characterhealth;
    }
    public void setCharacterhealth(int characterhealth) {
        this.characterhealth = characterhealth;
    }
    public int getCharacterpower() {
        return characterpower;
    }
    public void setCharacterpower(int characterpower) {
        this.characterpower = characterpower;
    }
    public void move() {
        System.out.println(getCharactername() + " di chuyen ve phia truoc");
    }
    public void jump() {
        System.out.println(getCharactername() + " dang nhay");
    }
    public void attack() {
        System.out.println(getCharactername() + " dang tan cong");
    }

}
