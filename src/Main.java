public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Mentor");
        System.out.println();

        System.out.println("Задача№1");
        int age = 18;
        if (age < 18) {
            System.out.println("Если возраст человека = " + age +
                    " лет, то он не достиг совершеннолетия, нужно немного подождать");
        } else if (age >= 18) {
            System.out.println("Если возраст человека " + age + " лет, то он совершеннолетний!");
        } System.out.println();
        System.out.println("Задача№2");
        int temperature = 6;
        if (temperature >= 5) {
            System.out.println( temperature + " градусов. Сегодня тепло, можно идти без шапки." );
        } else if (temperature < 5) {
            System.out.println(temperature + " градусов. На улице холодно, нужно надеть шапку.");
        } System.out.println();

        System.out.println("Задача№3");
        int speed = 59;
        if (speed >= 60) {
            System.out.println("Если скорость " + speed + " км/ч, то придется заплатить штраф!");
        } else if (speed < 60) {
            System.out.println("Если скорость " + speed + " км/ч, то можно ездить спокойно!");
        } System.out.println();

        System.out.println("Задача№4");
        int years = 38;
        if (years >= 2 && years <= 6) {
            System.out.println("Если возраст человека равен " + years + " лет, то ему нужно ходить в детский сад.");
        } else if (years >= 7 && years <= 17) {
            System.out.println("Если возраст человека равен " + years + " лет, то ему нужно ходить в школу.");
        } else if (years >= 18 && years <= 24) {
            System.out.println("Если возраст человека равен " + years + " лет, то его место в университете.");
        } else {
            System.out.println("Если возраст человека равен " + years + " лет, то ему пора ходить на работу.");
        } System.out.println();

        System.out.println("Задача№5");
        int childsAge = 3;
        if (childsAge < 5) {
            System.out.println("Если возраст ребенка равен " + childsAge + ", то он не может кататься на аттракционе.");
        } else if (childsAge >= 5 && childsAge < 14) {
            System.out.println("Если возраст ребенка равен " + childsAge +
                    ", то он может кататься на аттракционе в сопровождении.");
        } else {
            System.out.println("Если возраст ребенка равен " + childsAge +
                    ", то он может кататься на аттракционе без сопровождения.");
        } System.out.println();

        System.out.println("Задача№6");
        int place = 101;
        if (place < 60) {
            System.out.println("В вагоне " + place +
                    " человека. Занято менее 60 сидячих мест, значит, есть еще сидячие места");
        } else if (place >= 60 && place < 102) {
            System.out.println("В вагоне " + place + " человек. Сидячих мест нет, остались только стоячие места.");
        } else {
            System.out.println("Вагон полностью забит!");
        } System.out.println();

        System.out.println("Задача№7");
        int one = 87;
        int two = 20;
        int three = 9;
        if ( one >= two && one >= three) {
            System.out.println("а - наибольшее число!");
        } else if ( two >= one && two >= three) {
            System.out.println("b - наибольшее число!");
        } else {
            System.out.println("с - наибольшее число!");
        } System.out.println();

        System.out.println("Thanks to the mentors!");


    }
}