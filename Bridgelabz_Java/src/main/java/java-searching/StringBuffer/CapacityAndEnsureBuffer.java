/*
 * Capacity Management in StringBuffer
 * Problem:
 * Write a program that demonstrates how StringBuffer manages internal capacity
 * using capacity(), ensureCapacity(), length(), and setLength().
 *
 * Approach:
 * 1. Create an empty StringBuffer (default capacity is 16).
 * 2. Append strings and observe capacity growth (newCapacity = oldCapacity * 2 + 2).
 * 3. Call ensureCapacity() to pre-allocate space and avoid repeated reallocations.
 * 4. Use setLength() to truncate the buffer safely.
 *
 * Time Complexity: O(n) amortized
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CapacityAndEnsureBuffer {

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        System.out.println("Initial capacity: " + sb.capacity() + ", length: " + sb.length());

        sb.append("Java Programming"); // 16 characters, fits inside default capacity
        System.out.println("After 16 chars -> capacity: " + sb.capacity() + ", length: " + sb.length());

        sb.append(" Language"); // exceeds 16, triggers automatic capacity expansion
        System.out.println("After exceeding 16 -> capacity: " + sb.capacity() + ", length: " + sb.length());

        sb.ensureCapacity(100); // guarantee minimum capacity of 100
        System.out.println("After ensureCapacity(100) -> capacity: " + sb.capacity());

        sb.setLength(4); // truncate to first 4 characters
        System.out.println("After setLength(4): " + sb);
    }
}
