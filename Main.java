import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Actividad 1:
        System.out.println("Resultado de exámen");
        System.out.println("Primera nota: ");
        int noteOne = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Segunda nota: ");
        int noteTwo = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Tercera nota nota: ");
        int noteThree = scanner.nextInt();
        scanner.nextLine();
        double resultado = (double) ((noteOne + noteTwo + noteThree) / 3);
        System.out.println("Resultado: " + resultado);

        // Actividad 2:
        System.out.println("Datos del usuario");
        System.out.println("Nombre: ");
        String name = scanner.nextLine();
        System.out.println("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Nacionalidad: ");
        String nacionalidad = scanner.nextLine();
        System.out.println("Ocupación: ");
        String ocupacion = scanner.nextLine();
        System.out.println("Salario Mensual: ");
        int salario = scanner.nextInt();
        scanner.nextLine();
        System.out.printf(name + " " + edad + " " + nacionalidad + " " + ocupacion + " " + salario);
    }
}
