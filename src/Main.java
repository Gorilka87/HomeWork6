public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Mentor");
        System.out.println();

        System.out.println("Задача№1");
        int agte = 19;
        if (agte >= 18) {
            System.out.println("Если возраст человека " + agte + " лет, то он совершеннолетний!");
        } if (agte < 18) {
            System.out.println("Если возраст человека = " + agte +
                    " лет, то он не достиг совершеннолетия, нужно немного подождать");
        } System.out.println();
        System.out.println("Задача№2");
        int temp = 3;
        if (temp >= 5) {
            System.out.println( temp + " градусов. Сегодня тепло, можно идти без шапки." );
        } if (temp < 5) {
            System.out.println(temp + " градусов. На улице холодно, нужно надеть шапку.");
        } System.out.println();

        System.out.println("Задача№3");
        int speed = 60;
        if (speed >= 60) {
            System.out.println("Если скорость " + speed + " км/ч, то придется заплатить штраф!");
        } if (speed < 60) {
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
        int childAge = 3;
        if (childAge < 5) {
            System.out.println("Если возраст ребенка равен " + childAge + ", то он не может кататься на аттракционе.");
        } else if (childAge >= 5 && childAge < 14) {
            System.out.println("Если возраст ребенка равен " + childAge +
                    ", то он может кататься на аттракционе в сопровождении.");
        } else {
            System.out.println("Если возраст ребенка равен " + childAge +
                    ", то он может кататься на аттракционе без сопровождения.");
        } System.out.println();

        System.out.println("Задача№6");
        int plase = 101;
        if (plase < 60) {
            System.out.println("В вагоне " + plase +
                    " человека. Занято менее 60 сидячих мест, значит, есть еще сидячие места");
        } else if (plase >= 60 && plase < 102) {
            System.out.println("В вагоне " + plase + " человек. Сидячих мест нет, остались только стоячие места.");
        } else {
            System.out.println("Вагон полностью забит!");
        } System.out.println();

        System.out.println("Задача№7");
        int a = 87;
        int b = 20;
        int c = 9;
        if ( a >= b && a >= c) {
            System.out.println("а - наибольшее число!");
        } else if ( b >= a && b >= c) {
            System.out.println("b - наибольшее число!");
        } else {
            System.out.println("с - наибольшее число!");
        } System.out.println();

        System.out.println("Thanks to the mentors!");


    }
}