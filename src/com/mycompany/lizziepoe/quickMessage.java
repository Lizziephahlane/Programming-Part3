package com.mycompany.lizziepoe;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class quickMessage {

    // array and variable declarations
    private static final int MAX_MESSAGES = 50;
    private String[] messageIDs = new String[MAX_MESSAGES];
    private String[] messageHashes = new String[MAX_MESSAGES];
    private String[] recipients = new String[MAX_MESSAGES];
    private String[] messageTexts = new String[MAX_MESSAGES];
    private String[] messageStatuses = new String[MAX_MESSAGES];
    private int messageCount = 0;

    // Run the messaging features.
    public void startMessaging() {

        // Populates arrays with test data if empty
        populateWithTestData();

        // Welcome message
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");

        int choice;

        // Main menu loop
        do {
            String menu = """
                    Please choose an option:
                    1) Search by Message ID
                    2) Search by Recipient
                    3) Delete by Message Hash
                    4) Quit
                    """;

            String inputChoice = JOptionPane.showInputDialog(menu);

            if (inputChoice == null) {
                choice = 4; // Treat cancel as Quit
            } else {
                try {
                    choice = Integer.parseInt(inputChoice);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid option. Please enter a number.");
                    choice = 0;
                }
            }

            switch (choice) {
                case 1 -> searchByMessageID();
                case 2 -> searchByRecipient();
                case 3 -> deleteByMessageHash();
                case 4 -> {
                    int confirm = JOptionPane.showConfirmDialog(
                            null,
                            "Are you sure you want to exit?",
                            "Confirm Exit",
                            JOptionPane.YES_NO_OPTION
                    );
                    if (confirm == JOptionPane.YES_OPTION) {
                        JOptionPane.showMessageDialog(null, "Goodbye!");
                    } else {
                        choice = 8; // prevent quitting
                    }
                }
                default -> JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
            }

        } while (choice != 4);
    }

    // Populates arrays with test data
    private void populateWithTestData() {

        if (messageCount > 0) {
            System.out.println("Skipping test data, arrays already populated.");
            return;
        }

        System.out.println("Loading hard-coded test data...");

        // Test Data 1
        messageIDs[0] = "2000980081";
        messageHashes[0] = "18:1:DIDCAKE";
        recipients[0] = "+27834557896";
        messageTexts[0] = "Did you get the cake?";
        messageStatuses[0] = "Sent";

        // Test Data 2
        messageIDs[1] = "1080060082";
        messageHashes[1] = "18:2:WHERETIME";
        recipients[1] = "+27838884567";
        messageTexts[1] = "Where are you? You are late! I have asked you to be on time.";
        messageStatuses[1] = "Stored";

        // Test Data 3
        messageIDs[2] = "1880960083";
        messageHashes[2] = "18:3:YOHO00GATE";
        recipients[2] = "+27834484567";
        messageTexts[2] = "Yoho000, I am at your gate.";
        messageStatuses[2] = "Disregarded";

        // Test Data 4
        messageIDs[3] = "1080089084";
        messageHashes[3] = "10:4:ITTIME";
        recipients[3] = "+27838884567";
        messageTexts[3] = "It is dinner time!";
        messageStatuses[3] = "Sent";

        // Test Data 5
        messageIDs[4] = "1080080095";
        messageHashes[4] = "10:5:OKYOU";
        recipients[4] = "+27838884567";
        messageTexts[4] = "Ok, I am leaving without you.";
        messageStatuses[4] = "Stored";

        messageCount = 5;
    }

    // Search by Message ID
    private void searchByMessageID() {
        String idToSearch = JOptionPane.showInputDialog("Enter Message ID to search for:");
        if (idToSearch == null || idToSearch.trim().isEmpty()) return;

        for (int i = 0; i < messageCount; i++) {
            if (idToSearch.equals(messageIDs[i])) {
                String details =
                        "Message Found:\n" +
                        "Recipient: " + recipients[i] + "\n" +
                        "Message: " + messageTexts[i] + "\n" +
                        "Status: " + messageStatuses[i];

                JOptionPane.showMessageDialog(null, details);
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Message ID not found.");
    }

    // Search by Recipient
    private void searchByRecipient() {
        String recipientToSearch = JOptionPane.showInputDialog("Enter Recipient's number to search for:");
        if (recipientToSearch == null || recipientToSearch.trim().isEmpty()) return;

        StringBuilder results = new StringBuilder("Messages for " + recipientToSearch + ":\n\n");
        boolean found = false;

        for (int i = 0; i < messageCount; i++) {
            if (recipientToSearch.equals(recipients[i])) {
                results.append("Message: ").append(messageTexts[i]).append("\n");
                results.append("Status: ").append(messageStatuses[i]).append("\n\n");
                found = true;
            }
        }

        if (found) {
            JOptionPane.showMessageDialog(null, new JScrollPane(new JTextArea(results.toString(), 10, 50)));
        } else {
            JOptionPane.showMessageDialog(null, "No messages found for that recipient.");
        }
    }

    // Delete by Message Hash
    private void deleteByMessageHash() {
        String hashToDelete = JOptionPane.showInputDialog("Enter Message Hash to delete:");
        if (hashToDelete == null || hashToDelete.trim().isEmpty()) return;

        int indexToDelete = -1;

        for (int i = 0; i < messageCount; i++) {
            if (hashToDelete.equals(messageHashes[i])) {
                indexToDelete = i;
                break;
            }
        }

        if (indexToDelete != -1) {
            String deletedMsgText = messageTexts[indexToDelete];

            // Shift left
            for (int i = indexToDelete; i < messageCount - 1; i++) {
                messageIDs[i] = messageIDs[i + 1];
                messageHashes[i] = messageHashes[i + 1];
                recipients[i] = recipients[i + 1];
                messageTexts[i] = messageTexts[i + 1];
                messageStatuses[i] = messageStatuses[i + 1];
            }

            // Clear last
            messageIDs[messageCount - 1] = null;
            messageHashes[messageCount - 1] = null;
            recipients[messageCount - 1] = null;
            messageTexts[messageCount - 1] = null;
            messageStatuses[messageCount - 1] = null;

            messageCount--;

            JOptionPane.showMessageDialog(null, "Message \"" + deletedMsgText + "\" successfully deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Message hash not found.");
        }
    }

    // ---------- MAIN METHOD ----------
    public static void main(String[] args) {
        quickMessage app = new quickMessage();
        app.startMessaging();
    }
}
