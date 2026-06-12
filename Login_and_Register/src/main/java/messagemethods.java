/**
 *
 * @author moele
 */
import java.util.ArrayList;
import java.util.Scanner;

class messagemethods {

    private String  messageID;
    private int     messageNumber;
    private String  recipient;
    private String  messageText;
    private String  messageHash;
    private Scanner scanner;
    //This line creates the array that will hold all the data
    private static ArrayList<String> allSentMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;
    // NEW ARRAY LIST FOR STORING THE MESSAGES
    private static ArrayList<String> sentMessage = new ArrayList<>();
    private static ArrayList<String> discardMessages = new ArrayList<>();
    private static ArrayList<String> storedMessage = new ArrayList<>();
    private static ArrayList<String> messageHashs = new ArrayList<>();
    private static ArrayList<String> idMessage = new ArrayList<>();
    static String senderName = "";

    //This constructor runs when a new message object is create
    messagemethods(int msgCount, Scanner scanner) {
        this.messageNumber = msgCount;
        this.messageID     = generateID();
        this.scanner       = scanner;
    }
    

    // Generates 10 random ID digits 
    private String generateID() {
        long id = (long)(Math.random() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    public boolean checkMessageID(String messageID) {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell(String cell) {
        if (cell.startsWith("+") && cell.length() <= 12) {
            return "Cell number accepted.";
        }
        return "Invalid cell number. Must start with + and be no more than 12 characters.";
    }

    
    public String createMessageHash() {
        String idStart = messageID.length() >= 2
            ? messageID.substring(0, 2)
            : messageID;

        String[] words    = messageText.trim().split("\\s+");
        String firstWord  = words.length > 0 ? words[0] : "";
        String lastWord   = words.length > 1 ? words[words.length - 1] : firstWord;

        this.messageHash  = (idStart + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
        // This is to populate the idMessage and messageHashs for part 3//
        idMessage.add(this.messageID);
        messageHashs.add(this.messageHash);
        
        return this.messageHash;
        
    }

    public String messageSent() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1) Send Message");
        System.out.println("2) Discard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Your choice: ");

        String choice = scanner.nextLine();
        // UPDATED THE SWITCH SO THAT IT CAN RETRIVE THE MESSAGES THAT ARE STORED
        String entry = messageID + "\t" + messageHash + "\t" + recipient
             + "\t" + messageText + "\t" + senderName;
        switch (choice) {
         case "1":
                totalMessagesSent++;
                sentMessage.add(entry);       // NEW
                messageHashs.add(messageHash); // NEW
                idMessage.add(messageID);     // NEW
                return "Message successfully sent.";

        case "2":
                discardMessages.add(entry);  // NEW
                return "Message discarded.";

        case "3":
                storeMessage();
                storedMessage.add(entry);      
                messageHashs.add(messageHash); 
                idMessage.add(messageID);     
                return "Message successfully stored.";

            default:
                return "Invalid choice. Please select 1, 2, or 3.";
        }
    }

    public void storeMessage() {
        String json =
            "{\n" +
            "  \"messageID\": \""    + messageID    + "\",\n" +
            "  \"messageNumber\": "  + messageNumber + ",\n"  +
            "  \"sender\": \""  + senderName + "\",\n" +   
            "  \"recipient\": \""    + recipient    + "\",\n" +
            "  \"message\": \""      + messageText  + "\",\n" +
            "  \"hash\": \""         + messageHash  + "\"\n"  +
            "}\n";

        try (java.io.FileWriter fw = new java.io.FileWriter("newjson.json", true)) {
            fw.write(json);
            storedMessage.add(
            "ID: " + messageID + " | Hash: " + messageHash + " | To: "
              + recipient + " | Msg: " + messageText      
            );
            System.out.println("Saved to stored_messages.json");
        } catch (java.io.IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    
    public static String printMessages() {
        if (allSentMessages.isEmpty()) {
            return "No messages were sent this session.";
        }
        StringBuilder sb = new StringBuilder("\n===== ALL SENT MESSAGES =====\n");
        for (String msg : allSentMessages) {
            sb.append("→ ").append(msg).append("\n");
        }
        return sb.toString();
    }

    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // Setters
    public void setRecipient  (String r) { recipient   = r; }
    public void setMessageText(String m) { messageText = m; }

    // Getters
    public String getMessageID () { return messageID; }
    public String getMessageHash () { return messageHash; }
    public String getRecipient () { return recipient; }
    public String getMessageText () { return messageText; }
    // THIS MAKE STORING THE MESSAGES IN THE JSON FILE POSSIBLE
public static void showMessagesStored() {
    storedMessage.clear();
    java.io.File file = new java.io.File("stored_messages.json");
    if (!file.exists()) { System.out.println("No stored messages file found."); return; }

    try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(file))) {
        String line;
        String id = "", hash = "", recip = "", msg = "", sender = "";

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if      (line.contains("\"messageID\"")) id = extractValue(line);
            else if (line.contains("\"sender\"")) sender = extractValue(line);
            else if (line.contains("\"recipient\"")) recip  = extractValue(line);
            else if (line.contains("\"message\"")) msg = extractValue(line);
            else if (line.contains("\"hash\"")) hash = extractValue(line);
            else if (line.startsWith("}") && !id.isEmpty()) {
                storedMessage.add(id + "\t" + hash + "\t" + recip + "\t" + msg + "\t" + sender);
                if (!idMessage.contains(id))     idMessage.add(id);
                if (!messageHashs.contains(hash)) messageHashs.add(hash);
                id = ""; hash = ""; recip = ""; msg = ""; sender = "";
            }
        }
    } catch (java.io.IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }
}

    private static String extractValue(String line) {
            int keyClose = line.indexOf('"', line.indexOf('"') + 1);
            int colon    = line.indexOf(':', keyClose);
            if (colon < 0) return "";
            String val = line.substring(colon + 1).trim();
            if (val.endsWith(",")) val = val.substring(0, val.length() - 1).trim();
            if (val.startsWith("\"") && val.endsWith("\"")) return val.substring(1, val.length() - 1);
        return val;
}
    // THIS THE METHOD FOR RETRIVING THE RECIPIENT INFORMATION
    public static String SendersAndRecipients() {
    if (storedMessage.isEmpty()) return "No stored messages found.";
    StringBuilder sb = new StringBuilder("\n--- STORED MESSAGES: SENDER & RECIPIENT ---\n");
    for (String raw : storedMessage) {
        String[] p = raw.split("\t", -1);
        String from = (p.length > 4 && !p[4].isEmpty()) ? p[4] : senderName;
        sb.append("Sender: ").append(from)
          .append("  |  Recipient: ").append(p[2]).append("\n");
    }
    return sb.toString();
}

public static String longestMessage() {
    String longest = "";
    java.util.List<java.util.ArrayList<String>> all =
        java.util.Arrays.asList(sentMessage, storedMessage, discardMessages);
    for (java.util.ArrayList<String> arr : all) {
        for (String raw : arr) {
            String[] p   = raw.split("\t", -1);
            String   txt = p.length > 3 ? p[3] : "";
            if (txt.length() > longest.length()) longest = txt;
        }
    }
    return longest.isEmpty() ? "No messages found." : longest;
}

public static String findID(String searchID) {
    java.util.List<java.util.ArrayList<String>> all =
        java.util.Arrays.asList(sentMessage, storedMessage);
    for (java.util.ArrayList<String> arr : all) {
        for (String raw : arr) {
            String[] p = raw.split("\t", -1);
            if (p[0].equals(searchID))
                return "Recipient: " + p[2] + "\nMessage  : " + p[3];
        }
    }
    return "Message ID not found.";
}

public static String findRecipient(String searchRecipient) {
    StringBuilder sb = new StringBuilder();
    java.util.List<java.util.ArrayList<String>> all =
        java.util.Arrays.asList(sentMessage, storedMessage);
    for (java.util.ArrayList<String> arr : all) {
        for (String raw : arr) {
            String[] p = raw.split("\t", -1);
            if (p[2].equals(searchRecipient))
                sb.append(p[3]).append("\n");
        }
    }
    return sb.length() > 0 ? sb.toString().trim() : "No messages found for this recipient.";
}

public static String removeHash(String hash) {
    java.util.List<java.util.ArrayList<String>> all =
        java.util.Arrays.asList(storedMessage, sentMessage);
    for (java.util.ArrayList<String> arr : all) {
        java.util.Iterator<String> it = arr.iterator();
        while (it.hasNext()) {
            String[] p = it.next().split("\t", -1);
            if (p[1].equalsIgnoreCase(hash)) {
                String txt = p[3];
                it.remove();
                messageHashs.remove(p[1]);
                return "Message: \"" + txt + "\" successfully deleted.";
            }
        }
    }
    return "Message hash not found.";
}
public static String displayFullReport() {
    java.util.List<java.util.ArrayList<String>> all =
        java.util.Arrays.asList(sentMessage, storedMessage);
    boolean hasAny = false;
    for (java.util.ArrayList<String> a : all) if (!a.isEmpty()) { hasAny = true; break; }
    if (!hasAny) return "No messages to display.";

    StringBuilder sb = new StringBuilder("\n========== FULL MESSAGE REPORT ==========\n");
    for (java.util.ArrayList<String> arr : all) {
        for (String raw : arr) {
            String[] p = raw.split("\t", -1);
            sb.append("Hash      : ").append(p[1]).append("\n")
              .append("Recipient : ").append(p[2]).append("\n")
              .append("Message   : ").append(p[3]).append("\n")
              .append("------------------------------------------\n");
        }
    }
    return sb.toString();
}
    // GETTERS AND SETTERS FOR THE NEW ARRAY LIST
    public static ArrayList <String> getStoredMessage() { return storedMessage; }
    public static ArrayList <String> getDiscardMessages() { return discardMessages; }
    public static ArrayList <String> getMessageHashs() { return messageHashs; }
    public static ArrayList <String> getidMessage() { return idMessage; }
    public static ArrayList <String> getsentMessage() { return sentMessage; }
}


