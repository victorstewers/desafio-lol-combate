package entities;

public class Champion {
    private String name;
    private int life;
    private int attack;
    private int armor;

    public Champion(String name, int life, int attack, int armor) {
        this.name = name;
        this.life = life;
        this.attack = attack;
        this.armor = armor;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLife() {
        return this.life;
    }

    public int getAttack() {
        return this.attack;
    }

    public int getArmor() {
        return this.armor;
    }

    public void takeDamage(Champion other) {

        if (this.life > 0) {
            if (other.getAttack() > this.armor) {
                this.life -= (other.getAttack() - this.armor);
            } else {
                this.life--;
            }

        }
        if (this.life < 0) {
            this.life = 0;
        }
    }

    public String status() {
        if (this.life == 0) {
            return String.format("%s: %d de vida (morreu)", this.name, this.life);
        }
        return String.format("%s: %d de vida", this.name, this.life);
    }
}
