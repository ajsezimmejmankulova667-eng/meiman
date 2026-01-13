import java.util.Scanner;

public class main2546 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Здравствуйте!");

        System.out.print("Введите цену товара (в руб.): ");
        int price = scanner.nextInt();

        System.out.print("Введите вес товара (в кг.): ");
        int weight = scanner.nextInt();

        int customsFee = calculateCustoms(price, weight);

        System.out.println("Размер пошлины (в руб.) составит: " + customsFee);
    }

    public static int calculateCustoms(int price, int weight) {
        double priceFee = price * 0.01;
        int weightFee = weight * 100;
        return (int) (priceFee + weightFee);
    }
}

