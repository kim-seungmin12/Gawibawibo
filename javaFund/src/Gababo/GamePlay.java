package Gababo;

import java.util.Random;
import java.util.Scanner;

public class GamePlay {

    public static void gameplay(User user, Scanner sc) {

        Random r = new Random();
        System.out.print("가위(0) 바위(1) 보(2): ");

        String input = sc.next();
        int userselect = parseInput(input);

        if (userselect == -1) {
            System.out.println("잘못된 입력입니다.");
            return;
        }

        int com = r.nextInt(3);

        System.out.println("컴퓨터 : " + change(com));
        System.out.println(user.getId() + " : " + change(userselect));

        if (userselect == com) {
            System.out.println("무승부");
            user.addDraw();
        } else if (
            (userselect == 0 && com == 2) ||
            (userselect == 1 && com == 0) ||
            (userselect == 2 && com == 1)
        ) {
            System.out.println("승리!");
            user.addWin();
        } else {
            System.out.println("패배");
            user.addLose();
        }
    }

    // 입력값 → 숫자로 변환
    private static int parseInput(String input) {
        switch (input) {
            case "0":
            case "가위":
                return 0;
            case "1":
            case "바위":
                return 1;
            case "2":
            case "보":
                return 2;
            default:
                return -1;
        }
    }

    // 숫자 → 문자
    private static String change(int n) {
        switch (n) {
            case 0: return "가위";
            case 1: return "바위";
            case 2: return "보";
        }
        return "";
    }
}
