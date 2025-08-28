package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static Map<Integer, Book> library = new HashMap<>();
    private static int nextId = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Показать все книги");
            System.out.println("3. Найти книгу по ID");
            System.out.println("4. Удалить книгу");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    listBooks();
                    break;
                case "3":
                    getBookById();
                    break;
                case "4":
                    deleteBook();
                    break;
                case "0":
                    System.out.println("Выход из программы...");
                    return;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private static void addBook() {
        System.out.print("Введите название книги: ");
        String title = scanner.nextLine();
        System.out.print("Введите автора книги: ");
        String author = scanner.nextLine();

        Book book = new Book(nextId, title, author);
        library.put(nextId, book);
        System.out.println("Книга добавлена с ID: " + nextId);
        nextId++;
    }

    private static void listBooks() {
        if (library.isEmpty()) {
            System.out.println("Библиотека пуста.");
            return;
        }
        System.out.println("Список книг:");
        for (Book book : library.values()) {
            System.out.println(book);
        }
    }

    private static void getBookById() {
        System.out.print("Введите ID книги: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Book book = library.get(id);
            if (book != null) {
                System.out.println(book);
            } else {
                System.out.println("Книга с таким ID не найдена.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID должен быть числом.");
        }
    }

    private static void deleteBook() {
        System.out.print("Введите ID книги для удаления: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (library.remove(id) != null) {
                System.out.println("Книга удалена.");
            } else {
                System.out.println("Книга с таким ID не найдена.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID должен быть числом.");
        }
    }
}