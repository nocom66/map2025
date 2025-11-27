package UI;

import java.util.Scanner;

import repository.InMemoryRepository;



public class Ui {
    private static final Scanner sc = new Scanner(System.in);
    private static final Service service = new Service(new InMemoryRepository<>());

private static void loadDefaults() {
        service.addCardio("100", false, 5);
        service.addCardio("200", true,9);
        service.addStrength("100", false, 7, "arms");
        service.addStrength("200", true, 9, "core");
    }

}
