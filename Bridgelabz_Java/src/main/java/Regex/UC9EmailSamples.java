
/*
 * UC9EmailSamples - Email Validation using Regular Expressions
 * Tests multiple email addresses against a regex pattern to determine validity.
 * The regex validates standard email format with support for:
 * - Alphanumeric username with optional . _ + - separators
 * - Domain with subdomains
 * - TLD of 2 or more letters
 */

package main.java.Regex;

import java.util.regex.Pattern;

public class UC9EmailSamples {
    public static void main(String[] args) {

        // Regular expression for email validation:
        // ^[A-Za-z0-9]+           - Username starts with alphanumeric
        // ([._+-][A-Za-z0-9]+)*   - Optional special char separators in username
        // @                       - Literal @ symbol
        // [A-Za-z0-9]+            - Domain name starts with alphanumeric
        // (\.[A-Za-z0-9]+)*       - Optional subdomains
        // \.                      - Literal dot before TLD
        // [A-Za-z]{2,}$           - TLD of 2 or more letters
        String regex =
                "^[A-Za-z0-9]+([._+-][A-Za-z0-9]+)*@"
                + "[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*\\."
                + "[A-Za-z]{2,}$";

        // Array of test email addresses (mix of valid and invalid)
        String[] emails = {
            "abc@yahoo.com",                    // Valid
            "abc-100@yahoo.com",                // Valid (hyphen in username)
            "abc.100@yahoo.com",                // Valid (dot in username)
            "abc111@abc.com",                   // Valid
            "abc-100@abc.net",                  // Valid
            "abc.100@abc.com.au",               // Valid (subdomain)
            "abc@1.com",                        // Valid (numeric domain)
            "abc@gmail.com.com",                // Valid (double domain)
            "abc+100@gmail.com",                // Valid (plus in username)
            "abc",                              // Invalid (no @)
            "abc@.com.my",                      // Invalid (domain starts with dot)
            "abc123@gmail.a",                   // Invalid (TLD too short)
            "abc123@.com",                      // Invalid (domain starts with dot)
            ".abc@abc.com",                     // Invalid (username starts with dot)
            "abc()*@gmail.com",                 // Invalid (invalid chars in username)
            "abc@%*.com",                       // Invalid (invalid domain chars)
            "abc..2002@gmail.com",              // Invalid (double dot in username)
            "abc.@gmail.com",                   // Invalid (dot before @)
            "abc@abc@gmail.com",                // Invalid (multiple @)
            "abc@gmail.com.1a",                 // Invalid (TLD has number)
            "abc@gmail.com.aa.au"               // Valid (multiple subdomains)
        };

        // Test each email against the regex pattern
        for (String email : emails) {
            if (Pattern.matches(regex, email)) {
                System.out.println(email + " -> Valid");
            } else {
                System.out.println(email + " -> Invalid");
            }
        }
    }
}
