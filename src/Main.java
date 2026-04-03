public class Main {
    public static void main(String[] args) {
        //Task1
        System.out.println("Задача 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Итерация цикла " + i);
        }
        //Task2
        System.out.println("Задача 2");
        for (int i = 10; i > 0; i--) {
            System.out.println("Итерация цикла " + i);
        }
        //Task3
        System.out.println("Задача 3");
        for (int i = 2; i <= 17; i = i + 2) {
            System.out.println("Итерация цикла " + i);
        }
        //Task4
        System.out.println("Задача 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println("Итерация цикла " + i);
        }
        //Task5
        System.out.println("Задача 5");
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + " год является високосным");
        }
        //Task6
        System.out.println("Задача 6");
        for (int i = 7; i <= 100; i = i + 7) {
            System.out.println(i);
        }
        //Task7
        System.out.println("Задача 7");
        for (int i = 1; i <= 1000; i = i * 2) {
            System.out.println(i);
        }
        //Task8
        System.out.println("Задача 8");
        int salary = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i = i + 1) {
            total = total + salary;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
        }
        //Task9
        System.out.println("Задача 9");
        int salary2 = 29000;
        int total2 = 0;
        for (int i = 1; i <= 12; i = i + 1) {
            total2 = total2 + salary2;
            total2 = total2 + total2 /100;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total2 + " рублей");
        }
        //Task10
        System.out.println("Задача 10");
        for (int i = 1; i <= 10; i = i + 1) {
            System.out.println("2 * " + i + " = " + (i * 2));
        }
    }
}