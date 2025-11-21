package lizziepoe;

import javax.swing.JOptionPane;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.Random;

public class Message {
    private String recipientNumber;
    private String messageText;
    private String messageHash;
    private String messageId;
    private static int totalMessages = 0;

    public Message(String recipientNumber, String messageText) {
        this.recipientNumber = recipientNumber;
        this.messageText = messageText;
        this.messageId = generateMessageId();
        this.messageHash = createMessageHash();
        totalMessages++;

        // Show confirmation pop-up when message is created
        JOptionPane.showMessageDialog(null,
                "Message created successfully!\n" +
                "Message ID: " + messageId + "\n" +
                "Recipient: " + recipientNumber,
                "Message Created",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean checkMessageLength() {
        boolean isValid = messageText.length() <= 250;
        if (!isValid) {
            JOptionPane.showMessageDialog(null,
                    "Message too long! It must not exceed 250 characters.",
                    "Length Error",
                    JOptionPane.WARNING_MESSAGE);
        }
        return isValid;
    }

    public boolean isValidRecipient() {
        boolean isValid = recipientNumber.matches("^\\+?\\d{7,15}$");
        if (!isValid) {
            JOptionPane.showMessageDialog(null,
                    "Invalid phone number format!\n" +
                    "It must include a '+' and 7–15 digits (e.g., +27812345678).",
                    "Invalid Recipient",
                    JOptionPane.ERROR_MESSAGE);
        }
        return isValid;
    }

    private String generateMessageId() {
        Random rand = new Random();
        long num = Math.abs(rand.nextLong() % 10000000000L);
        return String.format("%010d", num);
    }

    public String createMessageHash() {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(messageText.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString().toUpperCase(Locale.ROOT);
        } catch (NoSuchAlgorithmException e) {
            JOptionPane.showMessageDialog(null,
                    "Error creating message hash: " + e.getMessage(),
                    "Hash Error",
                    JOptionPane.ERROR_MESSAGE);
            return "HASH_ERROR";
        }
    }

    public static int getTotalMessages() {
        return totalMessages;
    }

    public String getRecipientNumber() { return recipientNumber; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    public String getMessageId() { return messageId; }

    @Override
    public String toString() {
        return "Message ID: " + messageId +
               "Message Hash: " + messageHash +
               "Recipient: " + recipientNumber +
               "Message: " + messageText + "\n";
    }
}
