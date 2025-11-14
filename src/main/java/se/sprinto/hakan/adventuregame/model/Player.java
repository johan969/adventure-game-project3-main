package se.sprinto.hakan.adventuregame.model;

public class Player extends AbstractCharacter {

    private String name;
    private int health;
    private int score;
    private int strength;

    private boolean foundKey;
    private boolean defeatedEnemy;
    private boolean openedChest;
    private boolean cellarKey;
    private boolean sword;
    private boolean wand;


    public boolean hasSword() {
        return sword;
    }

    public void setSword(boolean sword) {
        this.sword = sword;
    }

    public boolean hasWand() {
        return wand;
    }

    public void setWand(boolean wand) {
        this.wand = wand;
    }

    public void setCellarKey(boolean cellarKey) {
        this.cellarKey = cellarKey;
    }

    public boolean hasCellarKey() {
        return cellarKey;
    }

    public boolean hasFoundKey() {
        return foundKey;
    }

    public void setFoundKey(boolean foundKey) {
        this.foundKey = foundKey;
    }

    public boolean hasDefeatedEnemy() {
        return defeatedEnemy;
    }

    public void setDefeatedEnemy(boolean defeatedEnemy) {
        this.defeatedEnemy = defeatedEnemy;
    }

    public boolean hasOpenedChest() {
        return openedChest;
    }

    public void setOpenedChest(boolean openedChest) {
        this.openedChest = openedChest;
    }

    public boolean hasWon() {
        return foundKey && defeatedEnemy && openedChest && cellarKey && wand && sword;
    }


    private Player(Builder builder){
        super(builder.name, builder.health, builder.score, builder.strength);

    }

    public static class Builder{
        private String name;
        private int health;
        private int score;
        private int strength;

        public Builder name(String name){
            this.name = name;
            return this;
        }
        public Builder health(int health){
            this.health = health;
            return this;
        }
        public Builder score(int score){
            this.score = score;
            return this;
        }
        public Builder strength(int strength){
            this.strength = strength;
            return this;
        }


        public Player build(){
            return new Player(this);
        }

    }
    @Override
    public void attack(AbstractCharacter target) {
        target.setHealth(target.getHealth() - this.getStrength());

        if (!target.isAlive()) {
            addScore(50);
        }
    }
}
