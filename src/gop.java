import java.util.Scanner;

public class gop {

    static int earnings = 0;    // доходы
    static int spendings = 0;   // расходы

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите операцию и введите её номер:");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогообложения");

            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }

            try {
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
                        String expenseStr = scanner.nextLine();
                        int expense = Integer.parseInt(expenseStr);
                        spendings += expense;
                        break;
                    case 3:
                        chooseTaxSystem();
                        break;
                    default:
                        System.out.println("Такой операции нет");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод. Пожалуйста, введите число или 'end'.");
            }
        }
        System.out.println("Программа завершена!");
    }

    public static int taxEarnings(int earnings) {
        return earnings * 6 / 100;
    }

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }

    public static void chooseTaxSystem() {
        int taxUsnEarnings = taxEarnings(earnings);
        int taxUsnEarningsMinusSpendings = taxEarningsMinusSpendings(earnings, spendings);

        if (taxUsnEarnings == taxUsnEarningsMinusSpendings) {
            System.out.println("Можете выбрать любую систему налогообложения");
        } else if (taxUsnEarnings < taxUsnEarningsMinusSpendings) {
            System.out.println("Мы советуем вам УСН доходы");
            System.out.println("Ваш налог составит: " + taxUsnEarnings + " рублей");
            System.out.println("Налог на другой системе: " + taxUsnEarningsMinusSpendings + " рублей");
            System.out.println("Экономия: " + (taxUsnEarningsMinusSpendings - taxUsnEarnings) + " рублей");
        } else {
            System.out.println("Мы советуем вам УСН доходы минус расходы");
            System.out.println("Ваш налог составит: " + taxUsnEarningsMinusSpendings + " рублей");
            System.out.println("Налог на другой системе: " + taxUsnEarnings + " рублей");
            System.out.println("Экономия: " + (taxUsnEarnings - taxUsnEarningsMinusSpendings) + " рублей");
        }
    }
}




