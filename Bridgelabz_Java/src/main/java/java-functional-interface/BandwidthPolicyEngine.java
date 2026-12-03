
/*
Problem 8: Dynamic Network Traffic Policy Engine
Industry: Telecommunications
Difficulty: Medium
Functional concepts: BiFunction, BinaryOperator, Predicate, Function, Function Composition
Scenario: A telecommunications company manages network bandwidth for subscribers during peak hours.
All inputs are taken from the user.
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

// Data model: Subscriber ID; Subscription Plan (BASIC / PREMIUM / ENTERPRISE); Requested Bandwidth;
// Current Usage; Network Congestion Percentage; Priority Level
class Subscriber {
    private final String subscriberId;
    private final String subscriptionPlan; // BASIC, PREMIUM, ENTERPRISE
    private final double requestedBandwidth;
    private final double currentUsage;
    private final double networkCongestionPercentage;
    private final String priorityLevel;

    public Subscriber(String subscriberId, String subscriptionPlan, double requestedBandwidth,
                      double currentUsage, double networkCongestionPercentage, String priorityLevel) {
        this.subscriberId = subscriberId;
        this.subscriptionPlan = subscriptionPlan;
        this.requestedBandwidth = requestedBandwidth;
        this.currentUsage = currentUsage;
        this.networkCongestionPercentage = networkCongestionPercentage;
        this.priorityLevel = priorityLevel;
    }

    public String getSubscriberId() { return subscriberId; }
    public String getSubscriptionPlan() { return subscriptionPlan; }
    public double getRequestedBandwidth() { return requestedBandwidth; }
    public double getCurrentUsage() { return currentUsage; }
    public double getNetworkCongestionPercentage() { return networkCongestionPercentage; }
    public String getPriorityLevel() { return priorityLevel; }
}

// Custom functional interface: accepts subscriber information and returns allocated bandwidth
@FunctionalInterface
interface BandwidthPolicy {
    double allocate(Subscriber subscriber);
}

public class BandwidthPolicyEngine {

    // Plan maximums: BASIC 20 Mbps; PREMIUM 100 Mbps; ENTERPRISE 500 Mbps
    public static double getPlanLimit(String plan) {
        switch (plan.toUpperCase()) {
            case "BASIC": return 20.0;
            case "PREMIUM": return 100.0;
            case "ENTERPRISE": return 500.0;
            default: return 20.0;
        }
    }

    // BiFunction: Calculate available bandwidth based on requested bandwidth and congestion
    public static final BiFunction<Double, Double, Double> AVAILABLE_BANDWIDTH_CALCULATOR =
        (requestedBandwidth, congestion) -> {
            double reductionFactor;
            if (congestion < 30) {
                reductionFactor = 1.0;
            } else if (congestion <= 60) {
                reductionFactor = 0.8; // reduce by 20%
            } else {
                reductionFactor = 0.5; // reduce by 50%
            }
            return requestedBandwidth * reductionFactor;
        };

    // BinaryOperator: Select the minimum of requested bandwidth, plan limit, and available network bandwidth
    public static final BinaryOperator<Double> MIN_SELECTOR = Math::min;

    // Predicate: Identify subscribers who exceed their allocated bandwidth
    public static final Predicate<Subscriber> EXCEEDS_ALLOCATED_BANDWIDTH = subscriber ->
        subscriber.getCurrentUsage() > subscriber.getRequestedBandwidth();

    // BandwidthPolicy: Composed allocation pipeline
    public static final BandwidthPolicy ALLOCATION_POLICY = subscriber -> {
        double planLimit = getPlanLimit(subscriber.getSubscriptionPlan());
        double availableBandwidth = AVAILABLE_BANDWIDTH_CALCULATOR.apply(
            subscriber.getRequestedBandwidth(), subscriber.getNetworkCongestionPercentage());

        // Enterprise subscribers receive priority during severe congestion
        if ("ENTERPRISE".equalsIgnoreCase(subscriber.getSubscriptionPlan()) &&
            subscriber.getNetworkCongestionPercentage() > 60) {
            availableBandwidth = Math.min(planLimit, availableBandwidth * 1.2);
        }

        // Select minimum of requested, plan limit, and available
        double allocated = MIN_SELECTOR.apply(
            MIN_SELECTOR.apply(subscriber.getRequestedBandwidth(), planLimit),
            availableBandwidth
        );

        // Do not allocate negative bandwidth
        return Math.max(0, allocated);
    };

    // Validates subscriber constraints
    public static boolean isValid(Subscriber subscriber) {
        if (subscriber.getSubscriberId() == null || subscriber.getSubscriberId().trim().isEmpty()) {
            System.out.println("Error: Subscriber ID cannot be empty.");
            return false;
        }
        if (subscriber.getRequestedBandwidth() <= 0) {
            System.out.println("Error: Requested bandwidth must be positive.");
            return false;
        }
        if (subscriber.getNetworkCongestionPercentage() < 0 ||
            subscriber.getNetworkCongestionPercentage() > 100) {
            System.out.println("Error: Congestion must be between 0 and 100.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Subscriber> subscribers = new ArrayList<>();

        System.out.print("Enter number of subscribers: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nSubscriber " + (i + 1) + ":");
            System.out.print("Enter Subscriber ID: ");
            String subscriberId = scanner.nextLine();
            System.out.print("Enter Subscription Plan (BASIC/PREMIUM/ENTERPRISE): ");
            String subscriptionPlan = scanner.nextLine();
            System.out.print("Enter Requested Bandwidth (Mbps): ");
            double requestedBandwidth = scanner.nextDouble();
            System.out.print("Enter Current Usage (Mbps): ");
            double currentUsage = scanner.nextDouble();
            System.out.print("Enter Network Congestion Percentage (0-100): ");
            double networkCongestionPercentage = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter Priority Level: ");
            String priorityLevel = scanner.nextLine();

            subscribers.add(new Subscriber(subscriberId, subscriptionPlan, requestedBandwidth,
                currentUsage, networkCongestionPercentage, priorityLevel));
        }

        System.out.println("\n========== DYNAMIC NETWORK TRAFFIC POLICY ENGINE ==========");
        System.out.println();

        for (Subscriber subscriber : subscribers) {
            if (!isValid(subscriber)) {
                continue;
            }

            double allocated = ALLOCATION_POLICY.allocate(subscriber);
            String status = EXCEEDS_ALLOCATED_BANDWIDTH.test(subscriber) ? "EXCEEDS LIMIT" : "WITHIN LIMIT";

            System.out.println("Subscriber: " + subscriber.getSubscriberId());
            System.out.println("Plan: " + subscriber.getSubscriptionPlan());
            System.out.println("Requested: " + (int) subscriber.getRequestedBandwidth() + " Mbps");
            System.out.println("Allocated: " + (int) allocated + " Mbps");
            System.out.println("Status: " + status);
            System.out.println();
        }

        System.out.println("===========================================================");
        scanner.close();
    }
}
