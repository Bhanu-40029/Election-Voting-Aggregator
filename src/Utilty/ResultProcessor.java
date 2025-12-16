package Utilty;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

import Exceptions.DuplicateBoothEntryException;
import Exceptions.MalformedVoteRowException;
import Exceptions.NegativeValueException;

public abstract class ResultProcessor extends AbstractProcessor {

    public ResultProcessor(Validator validator) {
        super(validator);
    }

    // ----------------------------------------------------
    // 1. LOAD CSV DATA
    // ----------------------------------------------------
    @Override
    public List<BoothResult> loadData(String filePath)
            throws MalformedVoteRowException, DuplicateBoothEntryException,NegativeValueException {

        List<BoothResult> results = new ArrayList<>();
        Set<String> duplicateCheck = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine(); // Skip header
            int lineNo = 1;

            while ((line = br.readLine()) != null) {
                lineNo++;

                String[] parts = line.split(",");

                // STRICT validation
                if (parts.length != 5) {
                    System.out.println("Skipping line " + lineNo + " Expected 5 columns: " + line);
                    continue;
                }

                String booth = parts[0].trim();
                String constituency = parts[1].trim();
                String party = parts[2].trim();

                String key = booth + "-" + constituency + "-" + party;

                if (duplicateCheck.contains(key)) {
                    // Throw your custom exception instead of just skipping
                    throw new DuplicateBoothEntryException(
                        "Duplicate booth entry found at line " + lineNo + ": " + key
                    );
                }

                duplicateCheck.add(key);

                BoothResult brObj = new BoothResult(
                        booth,
                        constituency,
                        party,
                        Integer.parseInt(parts[3].trim()),
                        Integer.parseInt(parts[4].trim())
                );

                results.add(brObj);
            }

        } catch (Exception e) {
            throw new MalformedVoteRowException("File error: " + e.getMessage());
        }

        System.out.println("Total rows loaded: " + results.size());
        return results;
    }



    // ----------------------------------------------------
    // 2. AGGREGATION (Party Votes, Winner, Margin)
    // ----------------------------------------------------
    @Override
    public List<ConstituencySummary> aggregate(List<BoothResult> booths) {

        Map<String, Map<String, Integer>> constituencyMap = new HashMap<>();
        Map<String, Integer> registeredMap = new HashMap<>();

        for (BoothResult b : booths) {

            constituencyMap.putIfAbsent(b.getConstituency(), new HashMap<>());
            registeredMap.putIfAbsent(b.getConstituency(), 0);

            // party votes
            Map<String, Integer> partyVotes = constituencyMap.get(b.getConstituency());
            partyVotes.put(b.getParty(), partyVotes.getOrDefault(b.getParty(), 0) + b.getVotes());

            // registered voters
            registeredMap.put(b.getConstituency(),
                    registeredMap.get(b.getConstituency()) + b.getRegistered());
        }

        List<ConstituencySummary> list = new ArrayList<>();

        for (String c : constituencyMap.keySet()) {
            Map<String, Integer> partyVotes = constituencyMap.get(c);

            int totalVotes = partyVotes.values().stream().mapToInt(i -> i).sum();
            int totalReg = registeredMap.get(c);

            list.add(new ConstituencySummary(c, partyVotes, totalVotes, totalReg));
        }

        return list;
    }

    // ----------------------------------------------------
    // 3. DISPLAY OUTPUT
    // ----------------------------------------------------
    @Override
    public void display(List<ConstituencySummary> list) {
       // System.out.println("---- Constituency Summary ----");

        for (ConstituencySummary cs : list) {
            cs.display();  // Use its own display (shows winner)
        }
    }
    public void overallSummary(List<ConstituencySummary> list) {

        Map<String, Integer> partyWins = new HashMap<>();
        Map<String, Integer> partyVotes = new HashMap<>();
        int totalMargins = 0;

        for (ConstituencySummary cs : list) {

            // Count wins
            String winner = cs.getWinnerParty();
            partyWins.put(winner, partyWins.getOrDefault(winner, 0) + 1);

            // Add all party votes
            for (Map.Entry<String, Integer> e : cs.getTotalVotes().entrySet()) {
                partyVotes.put(e.getKey(),
                        partyVotes.getOrDefault(e.getKey(), 0) + e.getValue());
            }

            // Add margin
            totalMargins += cs.getWinningMargin();
        }

        // Find overall winner
        String finalWinner = null;
        int maxWins = 0;

        for (Map.Entry<String, Integer> e : partyWins.entrySet()) {
            if (e.getValue() > maxWins) {
                maxWins = e.getValue();
                finalWinner = e.getKey();
            }
        }

        System.out.println("---->>------>>> OVERALL STATE SUMMARY <<<------<<----");
        System.out.println("Overall Winner: " + finalWinner);
        System.out.println("Constituencies Won: " + maxWins);

        System.out.println("\nTotal Votes by Party:");
        for (Map.Entry<String, Integer> e : partyVotes.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        System.out.println("\nTotal Winning Margin (Combined): " + totalMargins);
    }
    
   
    

}
