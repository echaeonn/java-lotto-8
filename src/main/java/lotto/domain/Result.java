package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    private Result() {
        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }
    }

    public static Result from(List<Lotto> tickets, WinningNumbers winning) {
        Result r = new Result();
        for (Lotto ticket : tickets) {
            int matches = ticket.countMatches(winning.mainNumbers());
            boolean bonusMatch = (matches == 5) && ticket.contains(winning.bonus());
            Rank rank = Rank.of(matches, bonusMatch);
            r.add(rank);
        }
        return r;
    }

    private void add(Rank rank) {
        counts.put(rank, counts.get(rank) + 1);
    }

    public int countOf(Rank rank) {
        return counts.get(rank);
    }
}
