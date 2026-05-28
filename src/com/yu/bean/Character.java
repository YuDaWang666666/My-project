package com.yu.bean;

public class Character {
    public String name;
    public int hp;
    public int maxhp;
    public int attack;
    public int defense;


    //构造方法
    public Character() {
    }

    public Character(int attack, int defense, int hp, String name) {
        this.attack = attack;
        this.defense = defense;
        this.hp = hp;
        this.maxhp = hp;
        this.name = name;
    }

    // 1.判断生存
    public boolean isAlive() {
        return hp > 0;
    }

    // 2.恢复血量
    public void heal(int amount) {
        hp = Math.min(hp + amount, maxhp);
    }

    // 3.受到伤害
    public void takeDamage(int damage) {
        hp = Math.max(hp - damage, 0);
    }

    // 4.展示角色属性
    public void showCharacterInfo() {
        System.out.println("角色名称：" + name);
        System.out.println("血量：" + hp + "/" + maxhp);
        System.out.println("攻击力：" + attack);
        System.out.println("防御力：" + defense);
    }
}