package com.yu.bean;

public class EnemyCharacter extends Character {
    public String skill;
    public boolean defending; //当前人物是否处于防御状态

    public EnemyCharacter() {
    }

    public EnemyCharacter(String name, int hp, int attack, int defense, String skill) {
        super(attack, defense, hp, name);
        this.skill = skill;
    }

    @Override
    public void takeDamage(int damage) {
        if (defending) {
            damage = damage / 2 > 1 ? damage / 2 : 1;
            defending = false;
        }
        super.takeDamage(damage);
    }
}
