import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int earnings = 0; // Доход
        int spending = 0; // Расход

        // Цикл
        while (true) {
            // Вывод операции на консоль
            System.out.println("1. Введите новый доход:");
            System.out.println("2. Введите новый расход:");
            System.out.println("3. Выбрать систему налогообложения:");
            System.out.println("4. Введите end-чтобы завершить операцию.");

            String input = scanner.nextLine();

            // переменная  содержащая строковое значение и сравнение
            if ("end".equals(input)) {
                System.out.println("Программа завершина.");
                break;

            }
            // Преобразование строки в примитивный тип данных
            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    String moneyStr = scanner.nextLine();
                    int money = Integer.parseInt(moneyStr);
                    earnings += money;
                    break;

                case 2:
                    System.out.println("Введите сумму расхода:");
                    String conStr = scanner.nextLine();
                    int con = Integer.parseInt(conStr);
                    spending += con;
                    break;

                case 3:             // условия проверок УСН и выводов
                    int tax = taxEarningsMinusSpendings(earnings, spending);
                    int other = calculateWinTax(earnings);
                    if (tax == other) {
                        System.out.println("Можете выбрать любую систему налогооблажения " + earnings);
                        System.out.println("Налог: " + tax + " Рублей");

                    } else if (other < tax) {
                        int taxDeduction = tax - other;
                        System.out.println("Рекомендуем УСН доходы");
                        System.out.println("Ваш налог составит: " + other + " Рублей");
                        System.out.println("Налог на другой системе: " + tax);
                        System.out.println("Экономия " + taxDeduction + " рублей");

                    } else {
                        int savings = other - tax;
                        System.out.println("Рекомендуем УСН доход минус расход");
                        System.out.println("Выш налог составит " + tax + " Рублей");
                        System.out.println("Налог на системе УСН доход " + other);
                        System.out.println("Экономия " + savings + " Рублей");
                    }
                    break;
                default:
                    System.out.println("Такой операции нет");

            }
        }
    }
         //Метод расчёта УСН доход минус расход
    public static int taxEarningsMinusSpendings(int earnings, int spending) {
        int tax = (earnings - spending) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }
        // Медот расчёт УСН доход
    public static int calculateWinTax(int earnings) {
        int taxCal = earnings * 6 / 100;
        if (taxCal >= 0) {
            return taxCal;
        } else {
            return 0;
        }
        }
    }







