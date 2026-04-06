public class Main {
    public static void main(String[] args) {

        int [] wastes = new int [] {10_000, 50_000, 25_000, 15_000, 20_000} ;

        //Задача 1
        System.out.println("Задача 1");
        int sum = 0;
        for (int i = 0; i < wastes.length; i++) {
            sum += wastes[i];
        }
        System.out.println("Сумма трат за месяц составила "+ sum + " рублей");

        //Задача 2
        System.out.println("Задача 2");
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < wastes.length; i++) {
            if (wastes[i] < min) {
                min = wastes[i];
        }
            if (wastes[i] > max) {
                max = wastes[i];
            }
    }
        System.out.println("Минимальная сумма трат за неделю составила "+ min +" рублей");
        System.out.println("Максимальная сумма трат за неделю составила "+ max +" рублей");

        //Задача 3
        System.out.println("Задача 3");
        double average = (double) sum / wastes.length;
        System.out.println("Средняя сумма трат за месяц составила "+ average +" рублей");

        //Задача 4
        System.out.println("Задача 4");
        char [] reverseFullName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        for (int i = 0; i < reverseFullName.length/2; i++) {
            int leftIndex = i;
            int rightIndex = reverseFullName.length - i - 1;

            char temp = reverseFullName[leftIndex];
            reverseFullName[leftIndex] = reverseFullName[rightIndex];
            reverseFullName[rightIndex] = temp;
        }
        for (int i = 0; i < reverseFullName.length; i++) {
            System.out.print(reverseFullName[i]);
        }
    }
}