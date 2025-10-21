/*
 * Class: CMSC203
 * Instructor: Prof. Gray T. 
 * Description: Implements Caesar and Bellaso ciphers with ASCII range wrapping.
 * Due: 10/20/2025
 * Platform/compiler:  Eclipse 
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Name: Saron Bahta
 */



public class CryptoManager {
	
	private static final char LOWER_RANGE = ' ';  // ASCII 32
    private static final char UPPER_RANGE = '_';  // ASCII 95
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;  // 64

	/**
	 * This method determines if a string is within the allowable bounds of ASCII codes 
	 * according to the LOWER_RANGE and UPPER_RANGE characters
	 * @param plainText a string to be encrypted, if it is within the allowable bounds
	 * @return true if all characters are within the allowable bounds, false if any character is outside
	 */
    public static boolean isStringInBounds(String plainText) {
        for (char ch : plainText.toCharArray()) {
            if (ch < LOWER_RANGE || ch > UPPER_RANGE) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Encrypts a string according to the Caesar Cipher.  The integer key specifies an offset
	 * and each character in plainText is replaced by the character \"offset\" away from it 
	 * @param plainText an uppercase string to be encrypted.
	 * @param key an integer that specifies the offset of each character
	 * @return the encrypted string
	 */
    public static String caesarEncryption(String plainText, int key) {
        if (!isStringInBounds(plainText)) {
            return "The selected string is not in bounds, Try again.";
        }

        StringBuilder encryptedText = new StringBuilder();
        int shift = key % RANGE;

        for (char ch : plainText.toCharArray()) {
            int shiftedValue = ch + shift;
            if (shiftedValue > UPPER_RANGE) {
                shiftedValue = LOWER_RANGE + (shiftedValue - UPPER_RANGE - 1);
            }
            encryptedText.append((char) shiftedValue);
        }
        return encryptedText.toString();
    }
	
	/**
	 * Encrypts a string according the Bellaso Cipher.  Each character in plainText is offset 
	 * according to the ASCII value of the corresponding character in bellasoStr, which is repeated
	 * to correspond to the length of plainText
	 * @param plainText an uppercase string to be encrypted.
	 * @param bellasoStr an uppercase string that specifies the offsets, character by character.
	 * @return the encrypted string
	 */
    public static String bellasoEncryption(String plainText, String bellasoStr) {
        if (!isStringInBounds(plainText)) {
            return "The selected string is not in bounds, Try again.";
        }

        StringBuilder encryptedText = new StringBuilder();
        int keyLength = bellasoStr.length();

        for (int i = 0; i < plainText.length(); i++) {
            char ch = plainText.charAt(i);
            int keyValue = bellasoStr.charAt(i % keyLength);
            int shiftedValue = ch + keyValue;

            while (shiftedValue > UPPER_RANGE) {
                shiftedValue -= RANGE;
            }
            encryptedText.append((char) shiftedValue);
        }
        return encryptedText.toString();
    }
	
	/**
	 * Decrypts a string according to the Caesar Cipher.  The integer key specifies an offset
	 * and each character in encryptedText is replaced by the character \"offset\" characters before it.
	 * This is the inverse of the encryptCaesar method.
	 * @param encryptedText an encrypted string to be decrypted.
	 * @param key an integer that specifies the offset of each character
	 * @return the plain text string
	 */
	public static String caesarDecryption(String encryptedText, int key) {
        StringBuilder decryptedText = new StringBuilder();
        int shift = key % RANGE;

        for (char ch : encryptedText.toCharArray()) {
            int shiftedValue = ch - shift;
            if (shiftedValue < LOWER_RANGE) {
                shiftedValue = UPPER_RANGE - (LOWER_RANGE - shiftedValue - 1);
            }
            decryptedText.append((char) shiftedValue);
        }
        return decryptedText.toString();
    }
	
	/**
	 * Decrypts a string according the Bellaso Cipher.  Each character in encryptedText is replaced by
	 * the character corresponding to the character in bellasoStr, which is repeated
	 * to correspond to the length of plainText.  This is the inverse of the encryptBellaso method.
	 * @param encryptedText an uppercase string to be encrypted.
	 * @param bellasoStr an uppercase string that specifies the offsets, character by character.
	 * @return the decrypted string
	 */
	public static String bellasoDecryption(String encryptedText, String bellasoStr) {
        StringBuilder decryptedText = new StringBuilder();
        int keyLength = bellasoStr.length();

        for (int i = 0; i < encryptedText.length(); i++) {
            char ch = encryptedText.charAt(i);
            int keyValue = bellasoStr.charAt(i % keyLength);
            int shiftedValue = ch - keyValue;

            while (shiftedValue < LOWER_RANGE) {
                shiftedValue += RANGE;
            }
            decryptedText.append((char) shiftedValue);
        }
        return decryptedText.toString();
    }
}
