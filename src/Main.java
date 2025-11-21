//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");

        int age = 22;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        }
        if (age < 18) {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }

        System.out.println("Задача 2");

        int temperature = 25;
        if (temperature < 5) {
            System.out.println("На улице холодно, нужно надеть шапку");
        }
        else {
            System.out.println("Сегодня тепло, можно идти без шапки");
        }

        System.out.println("Задача 3");

        int speed = 141;
        if (speed <=60) {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }
        else {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        }

        System.out.println("Задача 4");

        int years = 22;
        if (years >= 2 & years <=6) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в детский сад");
        }
        if (years >= 7 & years <=17) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в школу");
        }
        if (years >= 18 & years <=24) {
            System.out.println("Если возраст человека равен " + years + ", то его место в университете");
        }
        if (years > 24) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить на работу");
        }

        System.out.println("Задача 5");

        int pupupu = 22;
        if (pupupu < 5) {
            System.out.println("Если возраст ребенка равен " + pupupu + ", то ему нельзя кататься на аттракционе");
        }
        if (pupupu >= 5 & pupupu <= 14) {
            System.out.println("Если возраст ребенка равен " + pupupu + ", то ему можно кататься в сопровождении взрослого");
        }
        if (pupupu > 14) {
            System.out.println("Если возраст ребенка равен " + pupupu + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }

        System.out.println("Задача 6");

        int max = 102;
        int sit = 60;
        int stand = max - sit;
        int passenger = 31;
        if (passenger < sit) {
            System.out.println("В вагоне можно проехать сидя. Добро пожаловать!");
        }
        if (passenger >= sit) {
            System.out.println("В вагоне можно проехать стоя. Добро пожаловать!");
        }
        if (passenger >= 102) {
            System.out.println("К сожалению, вагон переполнен. Дождитесь другой вагон");
        }

        System.out.println("Задача 7");
        int one = 1;
        int two = 2;
        int three = 3;
        if (one >= two && one >= three) {
            System.out.println("Наибольшее число: " + one);
        }
        else if (two >= one && two >= three) {
            System.out.println("Наибольшее число: " + two);
        }
        else {
            System.out.println("Наибольшее число: " + three);
        }
    }
}