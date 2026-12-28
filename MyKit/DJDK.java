package MyKit;

public class DJDK {
    public static final String RESET  = "\u001B[0m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN   = "\u001B[36m";

    public static void line(String txt) {
        System.out.println(txt);
    }

    public static void say(String txt) {
        System.out.print(txt);
    }

    public static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void ColorTypeWriter(String color, String txt, int ms) {
        System.out.print(color);
        for (int i = 0; i < txt.length(); i++) {
            System.out.print(txt.charAt(i));
            sleep(ms);
        }
        System.out.println(RESET);
    }

    public static void typewriter(String txt, int ms) {
        for (int i = 0; i < txt.length(); i++) {
            System.out.print(txt.charAt(i));
            sleep(ms);
        }
        System.out.println();
    }

    public static void colorLine(String color, String txt) {
        line(color + txt + RESET);
    }

    public static void titles() {
        line("Dolgan Java Development Kit DJDK by Saniev Dolgan");
    }

    public static void name(int num, char rc, String go) {
        for (int i = 0; i < num; i++) {
            System.out.print(rc);
        }
        line("");
        line(go);
        for (int i = 0; i < num; i++) {
            System.out.print(rc);
        }
        line("");
    }

    public static void cat(String say) {
        String border = "-".repeat(say.length() + 2);
        line("  /\\_/\\     ." + border + ".");
        line(" ( o.o )  <  " + say + " |");
        line("  > ^ <     '" + border + "'");
        line(" /|   |\\ ");
        line("(_|   |_)");
    }

    public static void dog(String say) {
        String border = "-".repeat(say.length() + 2);
        line("   / \\__        ." + border + ".");
        line("  (    @\\___  <  " + say + " |");
        line("  /         O   '" + border + "'");
        line(" /   (_____/");
        line("/_____/   U");
    }

    public static int randomInt(int rand) {
        int sans = (int) (Math.random() * rand);
        return sans;
    }

    public static void hpBar(String heroName, int currentHp, int maxHp) {
        int totalBars = 10;
        int filled = Math.max(0, (currentHp * totalBars) / maxHp);
        String bar = "█".repeat(filled) + "░".repeat(totalBars - filled);
        String color = (filled <= 3) ? RED : GREEN;
        line(heroName + " [" + color + bar + RESET + "] " + currentHp + "/" + maxHp + " HP");
    }

    public static boolean chance(int percent) {
        return (randomInt(100) + 1) <= percent;
    }

    private static final java.util.Scanner SC = new java.util.Scanner(System.in);

    public static String input(String prompt) {
        say(prompt);
        return SC.nextLine();
    }

    public static int inputInt(String prompt) {
        while (true) {
            say(prompt);
            try {
                return Integer.parseInt(SC.nextLine().trim());
            } catch (NumberFormatException e) {
                colorLine(RED, "Введи нормальное число!");
            }
        }
    }

    public static int menu(String title, String... options) {
        name(title.length() + 4, '=', "  " + title);
        for (int i = 0; i < options.length; i++) {
            line((i + 1) + ". " + options[i]);
        }
        while (true) {
            int choice = inputInt("Выбор (1-" + options.length + "): ");
            if (choice >= 1 && choice <= options.length) {
                return choice;
            }
            colorLine(RED, "Нет такого пункта!");
        }
    }
}
