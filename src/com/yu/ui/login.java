package com.yu.ui;

import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

import com.yu.bean.User;

public class login {
    public void start() {
        ArrayList<User> users = new ArrayList<>();
        while (true) {
            System.out.println("欢迎来到格斗游戏");
            System.out.println("请选择操作；1.登录  2.注册  3.退出");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    login(users);
                }
                case 2 -> {
                    register(users);
                }
                case 3 -> {
                    //停止虚拟机运行
                    System.out.println("感谢使用");
                    System.exit(0);
                }

            }
        }
    }

    //登录逻辑
    public void login(ArrayList<User> users) {
        System.out.println("用户选择了登录");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名：");
        String username = sc.next();

        // 1.判断用户名是否存在
        if (!contains(users, username)) {
            System.out.println("用户名" + username + "未注册");
            return;
        }

        // 2.判断用户状态是否禁用
        int index = findIndex(users, username);
        if (!users.get(index).isStatus()) {
            System.out.println("用户" + username + "已禁用");
            return;
        }


        // 3.判断密码（3次机会）
        int failedAttempts = 0;
        System.out.println("请输入密码");
        while (true) {
            String password = sc.next();
            if (!password.equals(users.get(index).getPassword())) {
                failedAttempts++;
                System.out.println("密码错误请重新输入，还剩" + (3 - failedAttempts) + "次机会");
                if (failedAttempts >= 3) {
                    System.out.println("密码错误次数过多，请重新登录");
                    return;
                }
                continue;
            }
            break;
        }
        // 4.验证码
        System.out.println("请输入验证码：");
        while (true) {
            String code = getcode();
            System.out.println("正确的验证码为" + code);
            String code1 = sc.next();
            if (!code1.equalsIgnoreCase(code)) {
                System.out.println("验证码错误，请重新输入");
                continue;
            } else {
                System.out.println("验证码正确");
                System.out.println("登录成功");
                Fighting f = new Fighting();
                f.GameStart(username);
                return;
            }
        }

    }

    //注册逻辑
    public void register(ArrayList<User> users) {
        System.out.println("用户选择了注册");
        String username = null;
        Scanner sc = new Scanner(System.in);
        //校验用户名
        while (true) {
            System.out.println("请输入用户名：");
            username = sc.next();
            // 1. 用户名限制；1.长度3-16 2.只能字母加数字，不能纯数字
            if (!checkLen(username, 3, 16)) {
                System.out.println("用户名长度不合规");
                continue;
            }
            if (!checkAlphaNum(username)) {
                System.out.println("用户名只能是字母加数字，不能纯数字, 可以纯字母");
                continue;
            }
            // 2. 用户名不能重复
            if (contains(users, username)) {
                System.out.println("用户名已存在");
                continue;
            }
            break;
        }
        String password = null;

        //校验密码
        while (true) {
            //校验密码
            System.out.println("请输入密码：");
            password = sc.next();
            //长度3-8
            if (!checkLen(password, 3, 8)) {
                System.out.println("密码长度要求3-8位");
                continue;
            }
            //只能字母加数字组合
            if (!checkAlphaNum2(password)) {
                System.out.println("密码只能是字母加数字组合");
                continue;
            }
            System.out.println("请再次输入密码：");
            String password2 = sc.next();
            //判断密码一致
            if (!password.equals(password2)) {
                System.out.println("两次输入的密码不一致");
                continue;
            }
            break;

        }

        //创建对象，添加到集合中
        System.out.println("注册成功！");
        User user = new User(username, password);
        users.add(user);
    }

    // 1.判断字符串长度是否合规
    public boolean checkLen(String str, int min, int max) {
        return str.length() >= min && str.length() <= max;
    }

    // 2.判断字符串中各种类型字符的个数
    public int[] checkTypeCount(String str) {
        int charCount = 0;
        int numCount = 0;
        int otherCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') {
                charCount++;
            } else if (c >= '0' && c <= '9') {
                numCount++;
            } else {
                otherCount++;
            }
        }
        return new int[]{charCount, numCount, otherCount};
    }

    // 3.判断字符串是否为字母加数字，不能纯数字,可以纯字母
    public boolean checkAlphaNum(String str) {
        int arr[] = checkTypeCount(str);
           /* 0是字母
            1是数字
            2是特殊字符*/
        return arr[0] > 0 && arr[1] >= 0 && arr[2] == 0;
    }

    // 4.判断字符串是否为字母加数字，不能纯数字,不能纯字母
    public boolean checkAlphaNum2(String str) {
        int arr[] = checkTypeCount(str);
        /* 0是字母
        1是数字
        2是特殊字符*/
        return arr[0] > 0 && arr[1] > 0 && arr[2] == 0;
    }

    // 5.判断集合中是否包含某个元素
    public boolean contains(ArrayList<User> users, String username) {
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            if (u.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    // 6.生成随机验证码
    public String getcode() {
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char) ('a' + i));
            list.add((char) ('A' + i));
        }
        StringBuilder sb = new StringBuilder();
        Random r = new Random();
        for (int i = 0; i < 4; i++) {
            int index = r.nextInt(list.size());
            char c = list.get(index);
            sb.append(c);
        }
        sb.append(r.nextInt(10));
        char[] arr = sb.toString().toCharArray();
        int i = r.nextInt(arr.length);
        char o = arr[arr.length - 1];
        arr[arr.length - 1] = arr[i];
        arr[i] = o;
        String code = new String(arr);
        return code;
    }

    // 7.获取账户在集合中的索引
    public int findIndex(ArrayList<User> users, String username) {
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            if (u.getUsername().equals(username)) {
                return i;
            }
        }
        return -1;
    }
}






