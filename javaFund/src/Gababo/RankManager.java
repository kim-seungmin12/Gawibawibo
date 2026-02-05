package Gababo;

import java.util.*;
import java.util.stream.Collectors;

public class RankManager {

    public static void show(Map<String, User> users, boolean desc) {

        Comparator<User> comp =
                Comparator.comparingDouble(User::getRanked);

        if (desc) {
            comp = comp.reversed();
        }

        List<User> list = users.values()
                               .stream()
                               .sorted(comp)
                               .collect(Collectors.toList());

        int rank = 1;
        for (User u : list) {
            System.out.printf(
                "%d위 %s | 승:%d 패:%d 무:%d | 승률:%.2f%n",
                rank++, u.getId(),
                u.getWin(), u.getLose(), u.getDraw(),
                u.getRanked()
            );
        }

    }
}
