import org.junit.jupiter.api.Test;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

public class messagemethodsTest {

    
    @Test
    void testValidCellNumber() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        String result = msg.checkRecipientCell("+27831234567");
        assertEquals("Cell number accepted.", result);
    }

    
    @Test
    void testCellNumberWithoutPlus() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        String result = msg.checkRecipientCell("27831234567");
        assertEquals("Invalid cell number. Must start with + and be no more than 12 characters.", result);
    }

    
    @Test
    void testCellNumberTooLong() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        String result = msg.checkRecipientCell("+278312345678");
        assertEquals("Invalid cell number. Must start with + and be no more than 12 characters.", result);
    }

    
    @Test
    void testMessageIDCorrectLength() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        assertTrue(msg.checkMessageID("1234567890"));
    }

    
    @Test
    void testMessageIDTooLong() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        assertFalse(msg.checkMessageID("12345678901"));
    }

    
    @Test
    void testMessageHashIsUpperCase() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        msg.setRecipient("+27831234567");
        msg.setMessageText("hello world");
        String hash = msg.createMessageHash();
        assertEquals(hash, hash.toUpperCase());
    }

    
    @Test
    void testMessageHashContainsMessageNumber() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        msg.setRecipient("+27831234567");
        msg.setMessageText("Hello World");
        String hash = msg.createMessageHash();
        assertTrue(hash.contains(":1:"));
    }

    
    @Test
    void testMessageHashFirstAndLastWord() {
        Scanner sc = new Scanner(System.in);
        messagemethods msg = new messagemethods(1, sc);
        msg.setRecipient("+27831234567");
        msg.setMessageText("Hello World");
        String hash = msg.createMessageHash();
        assertTrue(hash.endsWith("HELLOWORLD"));
    }

    
    @Test
    void testPrintMessagesWhenEmpty() {
        String result = messagemethods.printMessages();
        assertEquals("No messages were sent this session.", result);
    }

    
    @Test
    void testTotalMessagesStartsAtZero() {
        assertEquals(0, messagemethods.returnTotalMessages());
    }
}
