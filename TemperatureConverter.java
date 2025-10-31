package day3;
import java.util.*;
//windows+; for adding emojis
public class TemperatureConverter 
{
    public static void main(String[] args)
    {
        double kelvin, fahrenheit, celsius;
        int opt;
        String choice;
        Scanner sc = new Scanner(System.in);

        System.out.println("🌡️🌡️🌡️🌡️🌡️🌡️🌡️ Welcome To Temperature Converter 🌡️🌡️🌡️🌡️🌡️🌡️🌡️\n");

        System.out.println("1️.  Celsius → Fahrenheit");
        System.out.println("2️.  Celsius → Kelvin");
        System.out.println("3️.  Fahrenheit → Celsius");
        System.out.println("4️.  Fahrenheit → Kelvin");
        System.out.println("5️.  Kelvin → Celsius");
        System.out.println("6️.  Kelvin → Fahrenheit");

        do {
            System.out.println("\n--------------------------------------------------");
            System.out.print("👉 Choose an option (1–6): ");
            opt = sc.nextInt();

            switch (opt) {
                case 1:
                    System.out.print("🌡️ Enter temperature in Celsius: ");
                    celsius = sc.nextDouble();
                    fahrenheit = (celsius * 9 / 5) + 32;
                    System.out.println("\n---------------------------------------------");
                    System.out.printf("✅ Temperature in Fahrenheit: %.2f ℉\n", fahrenheit);
                    break;

                case 2:
                    System.out.print("🌡️ Enter temperature in Celsius: ");
                    celsius = sc.nextDouble();
                    kelvin = celsius + 273.15;
                    System.out.println("\n---------------------------------------------");
                    System.out.printf("✅ Temperature in Kelvin: %.2f K\n", kelvin);
                    break;

                case 3:
                    System.out.print("🌡️ Enter temperature in Fahrenheit: ");
                    fahrenheit = sc.nextDouble();
                    celsius = (fahrenheit - 32) * 5 / 9;
                    System.out.println("\n---------------------------------------------");
                    System.out.printf("✅ Temperature in Celsius: %.2f ℃\n", celsius);
                    break;

                case 4:
                    System.out.print("🌡️ Enter temperature in Fahrenheit: ");
                    fahrenheit = sc.nextDouble();
                    kelvin = (fahrenheit - 32) * 5 / 9 + 273.15;
                    System.out.println("\n---------------------------------------------");
                    System.out.printf("✅ Temperature in Kelvin: %.2f K\n", kelvin);
                    break;

                case 5:
                    System.out.print("🌡️ Enter temperature in Kelvin: ");
                    kelvin = sc.nextDouble();
                    celsius = kelvin - 273.15;
                    System.out.println("\n---------------------------------------------");
                    System.out.printf("✅ Temperature in Celsius: %.2f ℃\n", celsius);
                    break;

                case 6:
                    System.out.print("🌡️ Enter temperature in Kelvin: ");
                    kelvin = sc.nextDouble();
                    fahrenheit = (kelvin - 273.15) * 9 / 5 + 32;
                    System.out.println("\n---------------------------------------------");
                    System.out.printf("✅ Temperature in Fahrenheit: %.2f ℉\n", fahrenheit);
                    break;

                default:
                    System.out.println("⚠️ Please enter a valid option between 1 to 6!");
                    break;
            }

            sc.nextLine(); // consume leftover newline
            System.out.print("\n🔁 Do you want to continue (Yes/No)? ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("🎉 Thank you for using our Temperature Converter! Have a great day! ☀️");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        sc.close();
    }
}
