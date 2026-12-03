
/*
Problem 6: Automated Claim Fraud Assessment
Industry: Insurance
Difficulty: Medium
Functional concepts: Custom Functional Interface, Function, Predicate, BinaryOperator, andThen
Scenario: An insurance company wants a preliminary fraud assessment engine for claims.
All inputs are taken from the user.
*/

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

// Data model: Claim ID; Policy ID; Claim Amount; Policy Age in Months; Number of Previous Claims;
// Document Verification Status; Claim Category; Insured Value
class Claim {
    private final String claimId;
    private final String policyId;
    private final double claimAmount;
    private final int policyAgeMonths;
    private final int numberOfPreviousClaims;
    private final boolean documentsVerified;
    private final String claimCategory;
    private final double insuredValue;

    public Claim(String claimId, String policyId, double claimAmount, int policyAgeMonths,
                 int numberOfPreviousClaims, boolean documentsVerified, String claimCategory, double insuredValue) {
        this.claimId = claimId;
        this.policyId = policyId;
        this.claimAmount = claimAmount;
        this.policyAgeMonths = policyAgeMonths;
        this.numberOfPreviousClaims = numberOfPreviousClaims;
        this.documentsVerified = documentsVerified;
        this.claimCategory = claimCategory;
        this.insuredValue = insuredValue;
    }

    public String getClaimId() { return claimId; }
    public String getPolicyId() { return policyId; }
    public double getClaimAmount() { return claimAmount; }
    public int getPolicyAgeMonths() { return policyAgeMonths; }
    public int getNumberOfPreviousClaims() { return numberOfPreviousClaims; }
    public boolean isDocumentsVerified() { return documentsVerified; }
    public String getClaimCategory() { return claimCategory; }
    public double getInsuredValue() { return insuredValue; }
}

// Custom functional interface: accepts an insurance claim and returns a risk score
@FunctionalInterface
interface ClaimEvaluator {
    int evaluate(Claim claim);
}

public class ClaimFraudAssessment {

    // Function: Claim amount above 5,00,000 (+30)
    public static final Function<Claim, Integer> CLAIM_AMOUNT_RISK = claim ->
        claim.getClaimAmount() > 500000 ? 30 : 0;

    // Function: Policy age below 3 months (+25)
    public static final Function<Claim, Integer> POLICY_AGE_RISK = claim ->
        claim.getPolicyAgeMonths() < 3 ? 25 : 0;

    // Function: More than 3 previous claims (+20)
    public static final Function<Claim, Integer> CLAIM_FREQUENCY_RISK = claim ->
        claim.getNumberOfPreviousClaims() > 3 ? 20 : 0;

    // Function: Documents not verified (+35)
    public static final Function<Claim, Integer> DOCUMENT_VERIFICATION_RISK = claim ->
        claim.isDocumentsVerified() ? 0 : 35;

    // Function: Claim amount above 80% of insured value (+25)
    public static final Function<Claim, Integer> CLAIM_TO_INSURED_RISK = claim ->
        claim.getClaimAmount() > 0.8 * claim.getInsuredValue() ? 25 : 0;

    // BinaryOperator: Combine risk calculations
    public static final BinaryOperator<Integer> RISK_COMBINER = Integer::sum;

    // Predicate: Identify HIGH RISK claims (above 60)
    public static final Predicate<Integer> IS_HIGH_RISK = score -> score > 60;

    // Classify claim: 0–30 LOW RISK; 31–60 MEDIUM RISK; above 60 HIGH RISK
    public static String classifyRisk(int score) {
        if (score <= 30) return "LOW RISK";
        if (score <= 60) return "MEDIUM RISK";
        return "HIGH RISK";
    }

    // andThen pipeline: calculates risk score and converts to risk category
    public static final java.util.function.Function<Claim, String> RISK_PIPELINE =
        claim -> {
            int score = CLAIM_AMOUNT_RISK.apply(claim);
            score = RISK_COMBINER.apply(score, POLICY_AGE_RISK.apply(claim));
            score = RISK_COMBINER.apply(score, CLAIM_FREQUENCY_RISK.apply(claim));
            score = RISK_COMBINER.apply(score, DOCUMENT_VERIFICATION_RISK.apply(claim));
            score = RISK_COMBINER.apply(score, CLAIM_TO_INSURED_RISK.apply(claim));

            // Risk score must not exceed 100
            if (score > 100) score = 100;

            return classifyRisk(score);
        };

    // Validates claim constraints
    public static boolean isValid(Claim claim) {
        if (claim.getClaimId() == null || claim.getClaimId().trim().isEmpty()) {
            System.out.println("Error: Claim ID cannot be empty.");
            return false;
        }
        if (claim.getClaimAmount() <= 0) {
            System.out.println("Error: Claim amount must be positive.");
            return false;
        }
        if (claim.getInsuredValue() <= 0) {
            System.out.println("Error: Insured value must be positive.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Claim> claims = new ArrayList<>();

        System.out.print("Enter number of claims: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nClaim " + (i + 1) + ":");
            System.out.print("Enter Claim ID: ");
            String claimId = scanner.nextLine();
            System.out.print("Enter Policy ID: ");
            String policyId = scanner.nextLine();
            System.out.print("Enter Claim Amount: ");
            double claimAmount = scanner.nextDouble();
            System.out.print("Enter Policy Age in Months: ");
            int policyAgeMonths = scanner.nextInt();
            System.out.print("Enter Number of Previous Claims: ");
            int numberOfPreviousClaims = scanner.nextInt();
            System.out.print("Are Documents Verified? (true/false): ");
            boolean documentsVerified = scanner.nextBoolean();
            scanner.nextLine();
            System.out.print("Enter Claim Category: ");
            String claimCategory = scanner.nextLine();
            System.out.print("Enter Insured Value: ");
            double insuredValue = scanner.nextDouble();
            scanner.nextLine();

            claims.add(new Claim(claimId, policyId, claimAmount, policyAgeMonths,
                numberOfPreviousClaims, documentsVerified, claimCategory, insuredValue));
        }

        System.out.println("\n========== AUTOMATED CLAIM FRAUD ASSESSMENT ==========");
        System.out.println();

        for (Claim claim : claims) {
            if (!isValid(claim)) {
                continue;
            }

            int score = CLAIM_AMOUNT_RISK.apply(claim);
            score = RISK_COMBINER.apply(score, POLICY_AGE_RISK.apply(claim));
            score = RISK_COMBINER.apply(score, CLAIM_FREQUENCY_RISK.apply(claim));
            score = RISK_COMBINER.apply(score, DOCUMENT_VERIFICATION_RISK.apply(claim));
            score = RISK_COMBINER.apply(score, CLAIM_TO_INSURED_RISK.apply(claim));

            if (score > 100) score = 100;

            String classification = classifyRisk(score);

            if (IS_HIGH_RISK.test(score)) {
                System.out.println("Claim ID: " + claim.getClaimId());
                System.out.println("Risk Score: " + score);
                System.out.println("Classification: " + classification);
                System.out.println();
            }
        }

        System.out.println("======================================================");
        scanner.close();
    }
}
