package com.yu.ui;

import com.yu.bean.EnemyCharacter;
import com.yu.bean.Herocharacter;
import com.yu.bean.Character;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Fighting {
    Scanner sc = new Scanner(System.in);
    Random r = new Random();

    //启动游戏
    public void GameStart(String username) {
        System.out.println("|--------------------------------|");
        System.out.println("| 欢迎" + username + "来到格斗游戏  |");
        System.out.println("|--------------------------------|");

        //创建角色（名字+属性分配）
        Herocharacter player = createPlayerCharacter(username);
        System.out.println("|---------------------------------|");
        player.showCharacterInfo();
        player.showSkillList();
        System.out.println("|_________________________________|");

        //创建多个敌人的列表
        ArrayList<EnemyCharacter> enemyList = new ArrayList<>();
        enemyList.add(new EnemyCharacter("初级战士", 80, 15, 10, "猛击"));
        enemyList.add(new EnemyCharacter("中级战士", 100, 20, 15, "格斗"));
        enemyList.add(new EnemyCharacter("高级战士", 120, 25, 20, "技能1"));
        enemyList.add(new EnemyCharacter("超级战士", 150, 30, 25, "技能2"));
        enemyList.add(new EnemyCharacter("超级超级战士", 200, 35, 30, "技能3"));

        //准备战斗
        int count = 1; //战斗轮数
        int wins = 0;  //战斗胜利次数

        while (player.isAlive()) {
            //重置敌人属性，敌人属性每场hp+10.atk+3，def+2，第二场的时候开始增加。
            if (wins != 0) {
                for (int i = 0; i < enemyList.size(); i++) {
                    EnemyCharacter c = enemyList.get(i);
                    c.maxhp += 10;
                    c.hp = c.maxhp;
                    c.attack += 3;
                    c.defense += 2;
                    c.defending = false;
                }
            }

            //随机选一个敌人
            EnemyCharacter enemy = enemyList.get(r.nextInt(enemyList.size()));
            System.out.println("第" + count + "场战斗正式开始！你面对的是" + enemy.name);
            System.out.println("|---------------------------------|");
            enemy.showCharacterInfo();
            System.out.println("|---------------------------------|");

            //和单个敌人的战斗
            int round = 1;
            while (player.isAlive() && enemy.isAlive()) {
                System.out.println("第" + round + "轮开始！");
                System.out.println("你的血量为" + printHpBar(player));
                System.out.println("敌人的血量为" + printHpBar(enemy));

                //玩家回合
                System.out.println("-------我方回合-------");
                System.out.println("请选择攻击方式：");
                System.out.println("1.普通攻击");
                System.out.println("2.强力一击");
                System.out.println("3.生命汲取");
                playerTurn(player, enemy);
                System.out.println("-------敌方回合-------");
                enemyTurn(enemy, player);
                round++;
                System.out.println("--------------------------");
                if (!enemy.isAlive()) {
                    System.out.println("恭喜你，你赢了！");
                }
                if (!player.isAlive()) {
                    System.out.println("你输了！");
                    System.out.println("游戏结束！");
                    System.exit(0);
                }
                printHpBar(enemy);
                printHpBar(player);

            }
            count++;
        }


    }

    // 1.创建角色（名字+属性分配）
    public Herocharacter createPlayerCharacter(String username) {
        System.out.println("创建您的角色：");
        System.out.println("您的角色名称为：" + username);

        //属性分配
        int points = 20;
        String[] attributes = {"攻击力", "防御力", "生命值"};
        int[] values = new int[3];

        //利用一个循环分配属性点
        for (int i = 0; i < attributes.length; i++) {
            System.out.println("请输入分配" + attributes[i] + "点属性： （当前剩余）" + points + "（点）");
            int input = sc.nextInt();
            if (input < 0) {
                System.out.println("输入无效，自动分配 0 点属性");
                input = 0;
            }
            if (input > points) {
                System.out.println("输入无效，自动分配 " + points + " 点属性");
                input = points;
                points = 0;
            } else {
                points -= input;
            }
            values[i] = input;
        }

        //创建玩家对象
        Herocharacter player = new Herocharacter(30 + values[0] * 2, values[1] * 3, 100 + values[2] * 10, username);
        System.out.println("角色创建成功！");

        //添加玩家技能
        player.skillList.add("普通攻击");
        player.skillList.add("强力攻击");
        player.skillList.add("生命汲取");

        return player;
    }

    // 2.打印英雄的血条
    public String printHpBar(Character character) {
        int barLength = 10;
        int filled = (int) Math.round((double) character.hp / character.maxhp * barLength);
        filled = Math.max(0, Math.min(barLength, filled));
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < barLength; i++) {
            sb.append(i < filled ? "■" : "□");

        }
        sb.append("] ");
        sb.append(character.hp).append("/").append(character.maxhp);
        return sb.toString();
    }

    //玩家回合；选择行动（普通攻击、强力攻击、生命汲取）
    public void playerTurn(Herocharacter player, EnemyCharacter enemy) {
        while (true) {
            int choice = sc.nextInt();
            int damage;
            switch (choice) {
                case 1:
                    damage = calculateDamage(player, enemy);
                    enemy.takeDamage(damage);
                    System.out.println("你普通攻击了" + enemy.name + "，造成" + damage + "点伤害！");
                    return;
                case 2:
                    damage = (int) Math.round(calculateDamage(player, enemy) * 1.8);
                    enemy.takeDamage(damage);
                    player.takeDamage(10);
                    System.out.println("你强力攻击了" + enemy.name + "，造成" + damage + "点伤害！");
                    return;
                case 3:
                    if (player.hp <= 10) {
                        System.out.println("生命不足！请重新选择");
                        continue;
                    }
                    player.takeDamage(10);
                    int healAmount = r.nextInt(41) + 20;
                    player.heal(healAmount);
                    System.out.println("你恢复了" + healAmount + "点生命！");
                    return;
                default:
                    System.out.println("无效的选择，请重新选择！");
            }
        }
    }

    //敌人回合
    public void enemyTurn(EnemyCharacter enemy, Herocharacter player) {
        int action = r.nextInt(100);
        if (action < 20) {
            // 20%概率进入防御状态
            enemy.defending = true;
            System.out.println(enemy.name + "进入防御姿态！");
        } else if (action < 40 && enemy.skill != null) {
            // 20%概率使用技能，造成1.5倍伤害
            int damage = (int) Math.round(calculateDamage(enemy, player) * 1.5);
            player.takeDamage(damage);
            System.out.println(enemy.name + "使用了" + enemy.skill + "，对你造成" + damage + "点伤害！");
        } else {
            // 普通攻击
            int damage = Math.max(enemy.attack - player.defense, 1);
            player.takeDamage(damage);
            System.out.println(enemy.name + "对你造成" + damage + "点伤害！");
        }
    }

    //双方战斗造成的伤害
    public int calculateDamage(Character attacker, Character defender) {
        return Math.max(attacker.attack - defender.defense, 1);
    }
}



