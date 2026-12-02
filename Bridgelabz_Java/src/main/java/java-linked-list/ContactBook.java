/*

Contact Book using Linked List
Problem Statement: Implement a contact book using a singly linked list where each node stores a contact's name and phone number. Support add, search, delete, and display operations.

*/

package main.java.java-linked-list;

public class ContactBook {

    static class ContactNode {
        String name;
        String phone;
        ContactNode next;

        ContactNode(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }
    }

    ContactNode head;

    void addContact(String name, String phone) {
        ContactNode newContact = new ContactNode(name, phone);
        if (head == null) {
            head = newContact;
            return;
        }
        ContactNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newContact;
    }

    void searchContact(String name) {
        ContactNode current = head;
        while (current != null) {
            if (current.name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + current.name + " - " + current.phone);
                return;
            }
            current = current.next;
        }
        System.out.println("Contact not found: " + name);
    }

    void deleteContact(String name) {
        if (head == null) return;
        if (head.name.equalsIgnoreCase(name)) {
            head = head.next;
            System.out.println("Deleted: " + name);
            return;
        }
        ContactNode current = head;
        while (current.next != null) {
            if (current.next.name.equalsIgnoreCase(name)) {
                current.next = current.next.next;
                System.out.println("Deleted: " + name);
                return;
            }
            current = current.next;
        }
        System.out.println("Contact not found: " + name);
    }

    void displayContacts() {
        ContactNode current = head;
        System.out.println("Contact List:");
        while (current != null) {
            System.out.println(current.name + " - " + current.phone);
            current = current.next;
        }
    }

    public static void main(String[] args) {
        ContactBook book = new ContactBook();
        book.addContact("Rahul", "9876543210");
        book.addContact("Aman", "9123456789");
        book.addContact("Riya", "9988776655");
        book.displayContacts();
        book.searchContact("Aman");
        book.deleteContact("Riya");
        book.displayContacts();
    }
}


