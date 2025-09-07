package org.example;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PolybiusSquareCipher {

    private static final char[][] SQUARE_6x6 = {
            {'A', 'B', 'C', 'D', 'E', 'F'},
            {'G', 'H', 'I', 'J', 'K', 'L'},
            {'M', 'N', 'O', 'P', 'Q', 'R'},
            {'S', 'T', 'U', 'V', 'W', 'X'},
            {'Y', 'Z', '0', '1', '2', '3'},
            {'4', '5', '6', '7', '8', '9'}
    };

    private static final Map<Character, String> ENCODE_MAP = new HashMap<>();
    private static final Map<String, Character> DECODE_MAP = new HashMap<>();

    static {
        for (int row = 0; row < SQUARE_6x6.length; row++) {
            for (int col = 0; col < SQUARE_6x6[row].length; col++) {
                char character = SQUARE_6x6[row][col];
                String code = String.format("%d%d", row + 1, col + 1);

                ENCODE_MAP.put(character, code);
                DECODE_MAP.put(code, character);
            }
        }
    }

    public static String encrypt(String text) {
        text = text.toUpperCase();
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (ENCODE_MAP.containsKey(c)) {
                result.append(ENCODE_MAP.get(c)).append(" ");
            } else {
                result.append(c).append(" ");
            }
        }
        return result.toString().trim();
    }

    public static String decrypt(String codedText) {
        StringBuilder result = new StringBuilder();
        String[] parts = codedText.split(" ");

        for (String part : parts) {
            if (part.matches("\\d{2}") && DECODE_MAP.containsKey(part)) {
                result.append(DECODE_MAP.get(part));
            } else {
                result.append(part);
            }
        }
        return result.toString();
    }

    public static void printSquareTable() {
        System.out.println("\n=== Таблица квадрата Полибия 6x6 ===");
        System.out.println("    1   2   3   4   5   6");
        System.out.println("  +---+---+---+---+---+---+");

        for (int row = 0; row < SQUARE_6x6.length; row++) {
            System.out.print((row + 1) + " |");
            for (int col = 0; col < SQUARE_6x6[row].length; col++) {
                System.out.print(" " + SQUARE_6x6[row][col] + " |");
            }
            System.out.println("\n  +---+---+---+---+---+---+");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Шифр квадрата Полибия 6x6 ===");

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1 - Показать таблицу шифрования");
            System.out.println("2 - Зашифровать текст");
            System.out.println("3 - Расшифровать текст");
            System.out.println("4 - Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    printSquareTable();
                    break;

                case "2":
                    System.out.print("Введите текст для шифрования: ");
                    String textToEncrypt = scanner.nextLine();
                    if (!textToEncrypt.trim().isEmpty()) {
                        String encrypted = encrypt(textToEncrypt);
                        System.out.println("Зашифрованный текст: " + encrypted);
                    } else {
                        System.out.println("Ошибка: введена пустая строка");
                    }
                    break;

                case "3":
                    System.out.print("Введите цифры для расшифровки (через пробел): ");
                    String textToDecrypt = scanner.nextLine();
                    if (!textToDecrypt.trim().isEmpty()) {
                        String decrypted = decrypt(textToDecrypt);
                        System.out.println("Расшифрованный текст: " + decrypted);
                    } else {
                        System.out.println("Ошибка: введена пустая строка");
                    }
                    break;

                case "4":
                    System.out.println("Выход из программы...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }
}