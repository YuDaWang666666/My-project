import com.yu.ui.Fighting;
import com.yu.ui.login;

import java.sql.SQLOutput;

public class AppApplication {
    public static void main(String[] args) {

        // 功能一 登陆注册。。。
//        login l = new login();
//        l.start();
        Fighting f = new Fighting();
        f.GameStart("yu");
    }
}

