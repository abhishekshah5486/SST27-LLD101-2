package com.example.game;

public class DamageBoost extends CharacterDecorator {
    private final int additionalDamage;

    public DamageBoost(Character character, int additionalDamage) {
        super(character);
        this.additionalDamage = additionalDamage;
    }

    @Override
    public void attack() {
        System.out.println("Attacking with damage " + getDamage() + " using sprite " + getSprite());
    }

    @Override
    public int getDamage() {
        return character.getDamage() + additionalDamage;
    }
}


