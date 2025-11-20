import java.util.Scanner;

public class GreetingProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите ваше имя: ");
        String name = scanner.nextLine();
        
        String formattedName = formatName(name);
        
        System.out.println("Привет, " + formattedName + "!");
        
        scanner.close();
    }
    
    public static String formatName(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        
        return name.substring(0, 1).toUpperCase() + 
               name.substring(1).toLowerCase();
    }
}