import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    // this is a test mayyyy
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<String> options = new ArrayList<>();
    static {
        options.add("Exit");
    }

    private static String optMessage = """
            Message hooray!!
            \tMenu Options
            """;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(optMessage);
        for (int i = 0; i < options.size(); i++) {
            sb.append(String.format("\t%d. %s\n", i, options.get(i)));
        }
        optMessage = sb.toString();
    }

    public static void menuLoop() {
        System.out.println(optMessage);
    }
}