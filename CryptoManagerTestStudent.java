import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class CryptoManagerTestStudent {

    @Test
    public void testIsStringInBounds() {
        assertTrue(CryptoManager.isStringInBounds("HELLO WORLD"));
        assertFalse(CryptoManager.isStringInBounds("hello world")); // lowercase should fail
        assertFalse(CryptoManager.isStringInBounds("JAVA{ROCKS}")); // "{" is out of bounds
    }

    @Test
    public void testCaesarEncryption() {
        assertEquals("KHOOR", CryptoManager.caesarEncryption("HELLO", 3));
        assertEquals("CDE", CryptoManager.caesarEncryption("XYZ", 3)); // Wrap-around case
    }

    @Test
    public void testCaesarDecryption() {
        assertEquals("HELLO", CryptoManager.caesarDecryption("KHOOR", 3));
        assertEquals("XYZ", CryptoManager.caesarDecryption("CDE", 3)); // Wrap-around case
    }

    @Test
    public void testBellasoEncryption() {
        assertEquals("U\\MLQ", CryptoManager.bellasoEncryption("HELLO", "KEY"));
        assertEquals("UGVX", CryptoManager.bellasoEncryption("TEST", "ABCD"));
    }

    @Test
    public void testBellasoDecryption() {
        assertEquals("HELLO", CryptoManager.bellasoDecryption("U\\MLQ", "KEY"));
        assertEquals("TEST", CryptoManager.bellasoDecryption("UGVX", "ABCD"));
    }
}
