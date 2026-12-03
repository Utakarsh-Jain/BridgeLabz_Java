
/*
Problem 5: Real-Time Suspicious Login Detection
Industry: Cybersecurity
Difficulty: Medium
Functional concepts: Custom Functional Interface, Predicate, BiPredicate, Function, Stream API
Scenario: A cybersecurity company is developing an authentication monitoring system to detect suspicious login activities.
All inputs are taken from the user.
*/

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Data model: Login ID; User ID; IP Address; Login Timestamp; Location; Login Status (SUCCESS / FAILED); Device ID
class LoginRecord {
    private final String loginId;
    private final String userId;
    private final String ipAddress;
    private final Instant loginTimestamp;
    private final String location;
    private final String loginStatus; // SUCCESS, FAILED
    private final String deviceId;

    public LoginRecord(String loginId, String userId, String ipAddress, Instant loginTimestamp,
                       String location, String loginStatus, String deviceId) {
        this.loginId = loginId;
        this.userId = userId;
        this.ipAddress = ipAddress;
        this.loginTimestamp = loginTimestamp;
        this.location = location;
        this.loginStatus = loginStatus;
        this.deviceId = deviceId;
    }

    public String getLoginId() { return loginId; }
    public String getUserId() { return userId; }
    public String getIpAddress() { return ipAddress; }
    public Instant getLoginTimestamp() { return loginTimestamp; }
    public String getLocation() { return location; }
    public String getLoginStatus() { return loginStatus; }
    public String getDeviceId() { return deviceId; }
}

// Custom functional interface: accepts a list of login records and returns a list of suspicious user IDs
@FunctionalInterface
interface LoginAnalyzer {
    List<String> analyze(List<LoginRecord> records);
}

public class SuspiciousLoginDetector {

    // Predicate: Identify failed login attempts
    public static final Predicate<LoginRecord> IS_FAILED_LOGIN =
        record -> "FAILED".equalsIgnoreCase(record.getLoginStatus());

    // BiPredicate: Compare two records and identify geographically inconsistent logins
    public static final BiPredicate<LoginRecord, LoginRecord> IS_GEO_INCONSISTENT =
        (r1, r2) -> "SUCCESS".equalsIgnoreCase(r1.getLoginStatus()) &&
                   "SUCCESS".equalsIgnoreCase(r2.getLoginStatus()) &&
                   !r1.getLocation().equalsIgnoreCase(r2.getLocation()) &&
                   Duration.between(r1.getLoginTimestamp(), r2.getLoginTimestamp()).abs().toMinutes() <= 5;

    // Function: Generate a unique collection of suspicious user IDs
    public static final Function<List<LoginRecord>, Set<String>> SUSPICIOUS_USER_IDS =
        records -> {
            Map<String, Set<String>> userReasons = new HashMap<>();
            Map<String, List<LoginRecord>> userRecords = records.stream()
                .collect(Collectors.groupingBy(LoginRecord::getUserId));

            for (Map.Entry<String, List<LoginRecord>> entry : userRecords.entrySet()) {
                String userId = entry.getKey();
                List<LoginRecord> userLogins = entry.getValue();
                Set<String> reasons = new HashSet<>();

                // Rule 1: More than 3 failed login attempts within a 10-minute window
                List<Instant> failedTimes = userLogins.stream()
                    .filter(IS_FAILED_LOGIN)
                    .map(LoginRecord::getLoginTimestamp)
                    .sorted()
                    .collect(Collectors.toList());
                for (int i = 0; i < failedTimes.size(); i++) {
                    int count = 1;
                    for (int j = i + 1; j < failedTimes.size(); j++) {
                        if (Duration.between(failedTimes.get(i), failedTimes.get(j)).toMinutes() <= 10) {
                            count++;
                        } else break;
                    }
                    if (count > 3) reasons.add("Multiple Failed Login Attempts");
                }

                // Rule 2: Successful logins from two different geographical locations within 5 minutes
                for (int i = 0; i < userLogins.size(); i++) {
                    for (int j = i + 1; j < userLogins.size(); j++) {
                        if (IS_GEO_INCONSISTENT.test(userLogins.get(i), userLogins.get(j))) {
                            reasons.add("Multiple Geographic Logins");
                            break;
                        }
                    }
                    if (reasons.contains("Multiple Geographic Logins")) break;
                }

                // Rule 3: More than 2 different device IDs used within 15 minutes
                for (int i = 0; i < userLogins.size(); i++) {
                    Set<String> devices = new HashSet<>();
                    devices.add(userLogins.get(i).getDeviceId());
                    for (int j = i + 1; j < userLogins.size(); j++) {
                        if (Duration.between(userLogins.get(i).getLoginTimestamp(),
                                             userLogins.get(j).getLoginTimestamp()).abs().toMinutes() <= 15) {
                            devices.add(userLogins.get(j).getDeviceId());
                        }
                    }
                    if (devices.size() > 2) {
                        reasons.add("Multiple Device Usage");
                        break;
                    }
                }

                if (!reasons.isEmpty()) {
                    userReasons.put(userId, reasons);
                }
            }
            return userReasons.keySet();
        };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Instant now = Instant.now();

        List<LoginRecord> records = new ArrayList<>();

        System.out.print("Enter number of login records: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nLogin Record " + (i + 1) + ":");
            System.out.print("Enter Login ID: ");
            String loginId = scanner.nextLine();
            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine();
            System.out.print("Enter IP Address: ");
            String ipAddress = scanner.nextLine();
            System.out.print("Enter minutes from now (e.g., -120 for 120 mins ago): ");
            long minutesFromNow = scanner.nextLong();
            scanner.nextLine();
            System.out.print("Enter Location: ");
            String location = scanner.nextLine();
            System.out.print("Enter Login Status (SUCCESS/FAILED): ");
            String loginStatus = scanner.nextLine();
            System.out.print("Enter Device ID: ");
            String deviceId = scanner.nextLine();

            Instant timestamp = now.plus(Duration.ofMinutes(minutesFromNow));
            records.add(new LoginRecord(loginId, userId, ipAddress, timestamp,
                location, loginStatus, deviceId));
        }

        System.out.println("\n========== REAL-TIME SUSPICIOUS LOGIN DETECTION ==========");
        System.out.println();

        LoginAnalyzer analyzer = loginRecords -> new ArrayList<>(SUSPICIOUS_USER_IDS.apply(loginRecords));
        List<String> suspiciousUsers = analyzer.analyze(records);

        // Map user to reason for display
        Map<String, Set<String>> userReasons = new HashMap<>();
        Map<String, List<LoginRecord>> userRecords = records.stream()
            .collect(Collectors.groupingBy(LoginRecord::getUserId));

        for (Map.Entry<String, List<LoginRecord>> entry : userRecords.entrySet()) {
            String userId = entry.getKey();
            List<LoginRecord> userLogins = entry.getValue();
            Set<String> reasons = new HashSet<>();

            List<Instant> failedTimes = userLogins.stream()
                .filter(IS_FAILED_LOGIN)
                .map(LoginRecord::getLoginTimestamp)
                .sorted()
                .collect(Collectors.toList());
            for (int i = 0; i < failedTimes.size(); i++) {
                int count = 1;
                for (int j = i + 1; j < failedTimes.size(); j++) {
                    if (Duration.between(failedTimes.get(i), failedTimes.get(j)).toMinutes() <= 10) {
                        count++;
                    } else break;
                }
                if (count > 3) reasons.add("Multiple Failed Login Attempts");

                for (int k = 0; k < userLogins.size(); k++) {
                    for (int j = k + 1; j < userLogins.size(); j++) {
                        if (IS_GEO_INCONSISTENT.test(userLogins.get(k), userLogins.get(j))) {
                            reasons.add("Multiple Geographic Logins");
                            break;
                        }
                    }
                    if (reasons.contains("Multiple Geographic Logins")) break;
                }

                for (int m = 0; m < userLogins.size(); m++) {
                    Set<String> devices = new HashSet<>();
                    devices.add(userLogins.get(m).getDeviceId());
                    for (int j = m + 1; j < userLogins.size(); j++) {
                        if (Duration.between(userLogins.get(m).getLoginTimestamp(),
                                             userLogins.get(j).getLoginTimestamp()).abs().toMinutes() <= 15) {
                            devices.add(userLogins.get(j).getDeviceId());
                        }
                    }
                    if (devices.size() > 2) {
                        reasons.add("Multiple Device Usage");
                        break;
                    }
                }

                if (!reasons.isEmpty()) {
                    userReasons.put(userId, reasons);
                }
            }

            for (Map.Entry<String, Set<String>> reasonEntry : userReasons.entrySet()) {
                for (String reason : reasonEntry.getValue()) {
                    System.out.println("Security Alert: " + reasonEntry.getKey() +
                                       " Reason: " + reason);
                }
            }
        }

        System.out.println();
        System.out.println("===========================================================");
        scanner.close();
    }
}
