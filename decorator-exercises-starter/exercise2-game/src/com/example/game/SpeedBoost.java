package com.example.game;

public class SpeedBoost extends CharacterDecorator {
    private final int additionalSpeed;

    public SpeedBoost(Character character, int additionalSpeed) {
        super(character);
        this.additionalSpeed = additionalSpeed;
    }

    @Override
    public void move() {
        System.out.println("Moving at speed " + getSpeed() + " with sprite " + getSprite());
    }

    @Override
    public int getSpeed() {
        return character.getSpeed() + additionalSpeed;
    }
}


