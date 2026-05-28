package com.yu.bean;

import java.util.ArrayList;

public class Herocharacter extends Character {
    public ArrayList<String> skillList;

    public Herocharacter() {
        skillList = new ArrayList<>();
    }

    public Herocharacter(int attack, int defense, int hp, String name) {
        super(attack, defense, hp, name);
        skillList = new ArrayList<>();
    }

    // 显示技能列表
    public void showSkillList() {
        System.out.println("技能列表：");
        for (int i = 0; i < skillList.size(); i++) {
            System.out.println((i + 1) + "." + skillList.get(i));
        }
    }
}
