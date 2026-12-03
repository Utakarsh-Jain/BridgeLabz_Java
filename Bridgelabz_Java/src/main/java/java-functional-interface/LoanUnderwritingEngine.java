
/*
Problem 9: Multi-Stage Loan Underwriting and Approval Engine
Industry: FinTech
Difficulty: Hard
Functional concepts: Custom Functional Interfaces, Predicate, BiPredicate, Function, BiFunction,
                     UnaryOperator, Function Composition, Stream API, Collectors
Scenario: A FinTech company is building an automated loan underwriting engine.
All inputs are taken from the user.
*/

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

// Data model: Application ID; Customer ID; Monthly Income; Existing Monthly EMI; Requested Loan Amount;
// Credit Score; Employment Type; Employment Duration in Months; Previous Loan Default Count;
// Requested Tenure in Months
class LoanApplication {
    private final String applicationId;
    private final String customerId;
    private final double monthlyIncome;
    private final double existingMonthlyEmi;
    private final double requestedLoanAmount;
    private final int creditScore;
    private final String employmentType;
    private final int employmentDurationMonths;
    private final int previousLoanDefaultCount;
    private final int requestedTenureMonths;

    public LoanApplication(String applicationId, String customerId, double monthlyIncome,
                           double existingMonthlyEmi, double requestedLoanAmount, int creditScore,
                           String employmentType, int employmentDurationMonths,
                           int previousLoanDefaultCount, int requestedTenureMonths) {
        this.applicationId = applicationId;
        this.customerId = customerId;
        this.monthlyIncome = monthlyIncome;
        this.existingMonthlyEmi = existingMonthlyEmi;
        this.requestedLoanAmount = requestedLoanAmount;
        this.creditScore = creditScore;
        this.employmentType = employmentType;
        this.employmentDurationMonths = employmentDurationMonths;
        this.previousLoanDefaultCount = previousLoanDefaultCount;
        this.requestedTenureMonths = requestedTenureMonths;
    }

    public String getApplicationId() { return applicationId; }
    public String getCustomerId() { return customerId; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public double getExistingMonthlyEmi() { return existingMonthlyEmi; }
    public double getRequestedLoanAmount() { return requestedLoanAmount; }
    public int getCreditScore() { return creditScore; }
    public String getEmploymentType() { return employmentType; }
    public int getEmploymentDurationMonths() { return employmentDurationMonths; }
    public int getPreviousLoanDefaultCount() { return previousLoanDefaultCount; }
    public int getRequestedTenureMonths() { return requestedTenureMonths; }
}

// Loan decision record
class LoanDecision {
    private final String applicationId;
    private final String customerId;
    private final double dti;
    private final int creditScore;
    private final double sanctionedAmount;
    private final double interestRate;
    private final String decision;

    public LoanDecision(String applicationId, String customerId, double dti, int creditScore,
                        double sanctionedAmount, double interestRate, String decision) {
        this.applicationId = applicationId;
        this.customerId = customerId;
        this.dti = dti;
        this.creditScore = creditScore;
        this.sanctionedAmount = sanctionedAmount;
        this.interestRate = interestRate;
        this.decision = decision;
    }

    public String getApplicationId() { return applicationId; }
    public String getCustomerId() { return customerId; }
    public double getDti() { return dti; }
    public int getCreditScore() { return creditScore; }
    public double getSanctionedAmount() { return sanctionedAmount; }
    public double getInterestRate() { return interestRate; }
    public String getDecision() { return decision; }
}

// Custom functional interface: Loan eligibility
@FunctionalInterface
interface LoanEligibility {
    boolean isEligible(LoanApplication application);
}

public class LoanUnderwritingEngine {

    // Stage 1 – Eligibility: monthly income >= 25,000, credit score >= 650,
    // employment duration >= 12 months, previous defaults <= 1
    public static final LoanEligibility LOAN_ELIGIBILITY = application ->
        application.getMonthlyIncome() >= 25000 &&
        application.getCreditScore() >= 650 &&
        application.getEmploymentDurationMonths() >= 12 &&
        application.getPreviousLoanDefaultCount() <= 1;

    // Stage 2 – Financial risk: ToDoubleFunction for DTI = (Existing EMI / Monthly Income) * 100
    public static final java.util.function.ToDoubleFunction<LoanApplication> DTI_CALCULATOR =
        application -> (application.getExistingMonthlyEmi() / application.getMonthlyIncome()) * 100;

    // Predicate: Identify DTI above 40%
    public static final Predicate<LoanApplication> IS_DTI_ABOVE_40 =
        application -> DTI_CALCULATOR.applyAsDouble(application) > 40;

    // Stage 3 – Loan amount: BiFunction<LoanApplication, Double, Double>
    // Credit score 750+ → 5x monthly income; 700–749 → 4x; 650–699 → 3x.
    // Subtract existing EMI * requested tenure. Sanctioned amount cannot exceed requested amount.
    public static final BiFunction<LoanApplication, Double, Double> MAX_LOAN_CALCULATOR =
        (application, dti) -> {
            double multiplier;
            if (application.getCreditScore() >= 750) multiplier = 5.0;
            else if (application.getCreditScore() >= 700) multiplier = 4.0;
            else multiplier = 3.0;

            double maxAmount = application.getMonthlyIncome() * multiplier -
                (application.getExistingMonthlyEmi() * application.getRequestedTenureMonths());

            // Sanctioned amount cannot exceed requested amount
            return Math.min(Math.max(0, maxAmount), application.getRequestedLoanAmount());
        };

    // Stage 4 – Interest rate: Function<LoanApplication, Double>
    // score 800+ → 8%; 750–799 → 9%; 700–749 → 11%; 650–699 → 13%. Add 2% if DTI > 40%.
    public static final Function<LoanApplication, Double> INTEREST_RATE_CALCULATOR =
        application -> {
            double rate;
            if (application.getCreditScore() >= 800) rate = 8.0;
            else if (application.getCreditScore() >= 750) rate = 9.0;
            else if (application.getCreditScore() >= 700) rate = 11.0;
            else rate = 13.0;

            if (IS_DTI_ABOVE_40.test(application)) rate += 2.0;

            return rate;
        };

    // Stage 5 – Approval: UnaryOperator<LoanDecision>
    // eligible + DTI <= 40% + sanctioned > 0 → APPROVED;
    // eligible + DTI > 40% → MANUAL REVIEW; ineligible → REJECTED
    public static final UnaryOperator<LoanDecision> FINAL_APPROVAL = decision -> {
        if ("REJECTED".equalsIgnoreCase(decision.getDecision())) {
            return decision;
        }
        if (decision.getDti() <= 40 && decision.getSanctionedAmount() > 0) {
            return new LoanDecision(decision.getApplicationId(), decision.getCustomerId(),
                decision.getDti(), decision.getCreditScore(), decision.getSanctionedAmount(),
                decision.getInterestRate(), "APPROVED");
        } else if (decision.getDti() > 40) {
            return new LoanDecision(decision.getApplicationId(), decision.getCustomerId(),
                decision.getDti(), decision.getCreditScore(), decision.getSanctionedAmount(),
                decision.getInterestRate(), "MANUAL REVIEW");
        }
        return decision;
    };

    // Validates application constraints
    public static boolean isValid(LoanApplication application) {
        if (application.getApplicationId() == null || application.getApplicationId().trim().isEmpty()) {
            System.out.println("Error: Application ID cannot be empty.");
            return false;
        }
        if (application.getMonthlyIncome() <= 0) {
            System.out.println("Error: Monthly income must be positive.");
            return false;
        }
        if (application.getRequestedLoanAmount() <= 0) {
            System.out.println("Error: Requested loan amount must be positive.");
            return false;
        }
        return true;
    }

    // Round to two decimal places using BigDecimal
    public static double round2(double value) {
        return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<LoanApplication> applications = new ArrayList<>();

        System.out.print("Enter number of applications (minimum 100): ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nApplication " + (i + 1) + ":");
            System.out.print("Enter Application ID: ");
            String applicationId = scanner.nextLine();
            System.out.print("Enter Customer ID: ");
            String customerId = scanner.nextLine();
            System.out.print("Enter Monthly Income: ");
            double monthlyIncome = scanner.nextDouble();
            System.out.print("Enter Existing Monthly EMI: ");
            double existingMonthlyEmi = scanner.nextDouble();
            System.out.print("Enter Requested Loan Amount: ");
            double requestedLoanAmount = scanner.nextDouble();
            System.out.print("Enter Credit Score: ");
            int creditScore = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Employment Type: ");
            String employmentType = scanner.nextLine();
            System.out.print("Enter Employment Duration in Months: ");
            int employmentDurationMonths = scanner.nextInt();
            System.out.print("Enter Previous Loan Default Count: ");
            int previousLoanDefaultCount = scanner.nextInt();
            System.out.print("Enter Requested Tenure in Months: ");
            int requestedTenureMonths = scanner.nextInt();
            scanner.nextLine();

            applications.add(new LoanApplication(applicationId, customerId, monthlyIncome,
                existingMonthlyEmi, requestedLoanAmount, creditScore, employmentType,
                employmentDurationMonths, previousLoanDefaultCount, requestedTenureMonths));
        }

        System.out.println("\n========== LOAN UNDERWRITING REPORT ==========");
        System.out.println();

        List<LoanDecision> decisions = new ArrayList<>();

        for (LoanApplication app : applications) {
            if (!isValid(app)) {
                continue;
            }

            // Check duplicate application IDs
            boolean duplicate = decisions.stream()
                .anyMatch(d -> d.getApplicationId().equals(app.getApplicationId()));
            if (duplicate) {
                System.out.println("Warning: Duplicate application ID " + app.getApplicationId() + ". Skipping.");
                continue;
            }

            // Stage 1: Eligibility
            boolean eligible = LOAN_ELIGIBILITY.isEligible(app);
            if (!eligible) {
                decisions.add(new LoanDecision(app.getApplicationId(), app.getCustomerId(), 0, app.getCreditScore(),
                    0, 0, "REJECTED"));
                continue;
            }

            // Stage 2: DTI
            double dti = DTI_CALCULATOR.applyAsDouble(app);

            // Stage 3: Sanctioned amount
            double sanctioned = MAX_LOAN_CALCULATOR.apply(app, dti);

            // Rejected application must never enter loan-sanctioning stage
            if (sanctioned <= 0) {
                decisions.add(new LoanDecision(app.getApplicationId(), app.getCustomerId(), dti, app.getCreditScore(),
                    0, 0, "REJECTED"));
                continue;
            }

            // Stage 4: Interest rate
            double rate = INTEREST_RATE_CALCULATOR.apply(app);

            // Stage 5: Final approval
            LoanDecision decision = new LoanDecision(app.getApplicationId(), app.getCustomerId(), dti,
                app.getCreditScore(), sanctioned, rate, "PENDING");
            decision = FINAL_APPROVAL.apply(decision);
            decisions.add(decision);
        }

        // Display decisions
        for (LoanDecision decision : decisions) {
            System.out.println("Application ID: " + decision.getApplicationId());
            System.out.println("Customer ID: " + decision.getCustomerId());
            System.out.println("DTI: " + (int) decision.getDti() + "%");
            System.out.println("Credit Score: " + decision.getCreditScore());
            System.out.println("Sanctioned Amount: " + (int) decision.getSanctionedAmount());
            System.out.println("Interest Rate: " + (int) decision.getInterestRate() + "%");
            System.out.println("Decision: " + decision.getDecision());
            System.out.println();
        }

        // Stage 6 – Portfolio: Stream API and Collectors
        long total = decisions.size();
        long approved = decisions.stream().filter(d -> "APPROVED".equalsIgnoreCase(d.getDecision())).count();
        long rejected = decisions.stream().filter(d -> "REJECTED".equalsIgnoreCase(d.getDecision())).count();
        long manualReview = decisions.stream().filter(d -> "MANUAL REVIEW".equalsIgnoreCase(d.getDecision())).count();
        double avgSanctioned = decisions.stream()
            .filter(d -> d.getSanctionedAmount() > 0)
            .mapToDouble(LoanDecision::getSanctionedAmount)
            .average()
            .orElse(0);

        System.out.println("========== PORTFOLIO SUMMARY ==========");
        System.out.println("Total Applications: " + total);
        System.out.println("Approved: " + approved);
        System.out.println("Rejected: " + rejected);
        System.out.println("Manual Review: " + manualReview);
        System.out.println("Average Sanctioned Amount: " + (int) avgSanctioned);
        System.out.println();
        System.out.println("=======================================");
        scanner.close();
    }
}
