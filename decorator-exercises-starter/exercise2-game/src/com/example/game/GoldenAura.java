package com.example.game;

public class GoldenAura extends CharacterDecorator {
    private final String auraSprite = "golden.png";
    private final int speedBuff = 1;
    private final int damageBuff = 2;

    public GoldenAura(Character character) {
        super(character);
    }

    @Override
    public void move() {
        System.out.println("[Golden Aura] shimmering...");
        System.out.println("Moving at speed " + getSpeed() + " with sprite " + getSprite());
    }

    @Override
    public void attack() {
        System.out.println("[Golden Aura] empowered strike!");
        System.out.println("Attacking with damage " + getDamage() + " using sprite " + getSprite());
    }

    @Override
    public int getSpeed() {
        return character.getSpeed() + speedBuff;
    }

    @Override
    public int getDamage() {
        return character.getDamage() + damageBuff;
    }

    @Override
    public String getSprite() {
        return auraSprite;
    }
}


