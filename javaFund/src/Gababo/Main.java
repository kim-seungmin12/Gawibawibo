package Gababo;

import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Map<String, User> users = MemberInformation.load();
		User loginUser = null;
		while (true) {
			loginUser = null;
			while (loginUser == null) {
				System.out.print("ID 입력: ");
				String id = sc.nextLine();
				System.out.print("PW 입력: ");
				String pw = sc.nextLine();

				if (users.containsKey(id)) {
					User u = users.get(id);
					if (u.getPassword().equals(pw)) {
						if (u.getLastLogin() != null) {
							DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy년 MM월 dd일 a hh시 mm분");
							System.out.println("마지막 로그인: " + u.getLastLogin().format(f));
						}
						u.setLastLogin(java.time.LocalDateTime.now());
						loginUser = u;
					} else {
						System.out.println("비밀번호 오류");
					}
				} else {
					System.out.println("신규 회원입니다.");
					if (!Validation.email(id)) {
						System.out.println("이메일 형식이 아닙니다.");
						continue;
					}
					if (!Validation.password(pw)) {
						System.out.println("비밀번호 조건 불충족");
						continue;
					}
					loginUser = new User(id, pw);
					loginUser.setLastLogin(java.time.LocalDateTime.now());
					users.put(id, loginUser);
					System.out.println("회원가입 완료!");
				}
			}

			// 로그인 / 회원가입

			// 메인 메뉴
			while (loginUser != null) {
				System.out.println("\n1.로그아웃 2.게임 3.내전적 4.랭킹 5.비번변경");
				int menu = sc.nextInt();
				sc.nextLine();

				switch (menu) {
				case 1:
					MemberInformation.information(users);
					System.out.println("로그아웃");
					loginUser = null;
					break;

				case 2:
					GamePlay.gameplay(loginUser, sc);
					break;

				case 3:
					System.out.printf("승:%d 패:%d 무:%d 승률:%.2f%n", loginUser.getWin(), loginUser.getLose(),
							loginUser.getDraw(), loginUser.getRanked());
					break;

				case 4:
					System.out.print("1.오름 2.내림: ");
				    int r = sc.nextInt();
				    sc.nextLine();
				    if(r == 2) {
				    	RankManager.show(users, true);
				    }
				    if(r==1) {
				    	RankManager.show(users, false);
				    }
				    break;

				case 5:
					sc.nextLine();
				    System.out.print("새 비번: ");
				    String npw = sc.nextLine();
					if (Validation.password(npw)) {
						loginUser.setPassword(npw);
						System.out.println("변경 완료");
					} else {
						System.out.println("비번 조건 오류");
					}
					break;
				}
			}
		}
	}
}
