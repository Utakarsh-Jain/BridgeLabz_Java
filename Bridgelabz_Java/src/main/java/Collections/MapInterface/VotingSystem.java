
/*
 * Design a Voting System
 * Description:
 * Votes are stored in a HashMap (Candidate -> Votes).
 * TreeMap is used to display results in sorted order.
 * LinkedHashMap is used to maintain the order of votes.
 * Input is taken from the user.
 */

package main.java.Collections.MapInterface;

import java.util.*;
import java.util.Scanner;

class VotingSystem {

    // HashMap stores candidate names and their vote counts
    private HashMap<String, Integer> votes = new HashMap<>();

    // TreeMap stores candidates in alphabetical order
    private TreeMap<String, Integer> sortedVotes = new TreeMap<>();

    // LinkedHashMap maintains the order in which candidates first received votes
    private LinkedHashMap<String, Integer> insertionOrder = new LinkedHashMap<>();

    // Method to cast a vote for a candidate
    public void castVote(String candidate) {

        // Increase the candidate's vote count in HashMap
        votes.put(candidate, votes.getOrDefault(candidate, 0) + 1);

        // Update the candidate's vote count in TreeMap
        sortedVotes.put(candidate, sortedVotes.getOrDefault(candidate, 0) + 1);

        // Update the candidate's vote count in LinkedHashMap
        insertionOrder.put(candidate, insertionOrder.getOrDefault(candidate, 0) + 1);
    }

    // Display voting results in the order candidates first received votes
    public void displayVotesInInsertionOrder() {
        System.out.println("Votes in Insertion Order:");

        // Iterate through LinkedHashMap entries
        for (Map.Entry<String, Integer> entry : insertionOrder.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // Display voting results in alphabetical order of candidate names
    public void displayVotesSortedByName() {
        System.out.println("\nVotes Sorted by Name:");

        // Iterate through TreeMap entries (automatically sorted by keys)
        for (Map.Entry<String, Integer> entry : sortedVotes.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // Display voting results sorted by vote count
    public void displayVotesSortedByVotes() {
        System.out.println("\nVotes Sorted by Votes:");

        // Sort entries based on vote count in ascending order
        sortedVotes.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }

    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Create VotingSystem object
        VotingSystem votingSystem = new VotingSystem();

        // Ask the user to enter the total number of votes
        System.out.print("Enter number of votes: ");
        int n = scanner.nextInt();

        // Consume the leftover newline character
        scanner.nextLine();

        // Accept candidate names for each vote
        for (int i = 0; i < n; i++) {
            System.out.print("Enter candidate name: ");
            String candidate = scanner.nextLine();

            // Cast the vote for the entered candidate
            votingSystem.castVote(candidate);
        }

        // Display results in the order candidates first received votes
        votingSystem.displayVotesInInsertionOrder();

        // Display results alphabetically by candidate name
        votingSystem.displayVotesSortedByName();

        // Display results based on vote count
        votingSystem.displayVotesSortedByVotes();

        // Close Scanner
        scanner.close();
    }
}
