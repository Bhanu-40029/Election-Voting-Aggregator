package Utilty;

import java.util.*;

public class ReportGenerator {

    // ---------------------------------------------------------
    // 1. TOP 3 WINNING MARGINS
    // ---------------------------------------------------------
    public static void showTop3WinningMargins(List<ConstituencySummary> list) {

        System.out.println("----------TOP-3 WINNING MARGINS---------");

        list.stream()
            .sorted((a, b) -> b.getWinningMargin() - a.getWinningMargin())
            .limit(3)
            .forEach(cs -> {
                System.out.println(cs.getConstituency() + " -> "
                        + cs.getWinnerParty() + " won by "
                        + cs.getWinningMargin() + " votes");
            });

        System.out.println();
    }

    // ---------------------------------------------------------
    // 2. PARTY-WISE TOTAL VOTE SHARE
    // ---------------------------------------------------------
    public static void showPartyWiseShare(List<ConstituencySummary> list) {

        System.out.println("---------- PARTY-WISE TOTAL VOTE SHARE -----------");

        Map<String, Integer> partyTotals = new HashMap<>();
        int grandTotal = 0;

        for (ConstituencySummary cs : list) {
            for (Map.Entry<String, Integer> entry : cs.getTotalVotes().entrySet()) {
                String party = entry.getKey();
                int votes = entry.getValue();

                partyTotals.put(party, partyTotals.getOrDefault(party, 0) + votes);
                grandTotal += votes;
            }
        }

        for (String party : partyTotals.keySet()) {
            int votes = partyTotals.get(party);
            double share = (votes * 100.0) / grandTotal;

            System.out.printf("%s -> %d votes (%.2f%%)\n", party, votes, share);
        }

        System.out.println();
    }

    // ---------------------------------------------------------
    // 3. TURNOUT PERCENTAGE FOR EACH CONSTITUENCY
    // ---------------------------------------------------------
    public static void showTurnout(List<ConstituencySummary> list) {

        System.out.println("--> TURNOUT PERCENTAGE <--");

        for (ConstituencySummary cs : list) {

            double turnout = (cs.getTotalVoteCount() * 100.0) / cs.getTotalRegistered();

            System.out.printf("%s -> %.2f%% turnout\n",
                    cs.getConstituency(), turnout);
        }

        System.out.println();
    }

    // ---------------------------------------------------------
    // MASTER REPORT METHOD
    // ---------------------------------------------------------
    public static void generateReport(List<ConstituencySummary> list) {
        showTop3WinningMargins(list);
        showPartyWiseShare(list);
        showTurnout(list);
    }
}
