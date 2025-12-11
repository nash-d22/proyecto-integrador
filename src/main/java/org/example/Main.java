package org.example;

import org.example.models.Usuario;
import org.example.services.UsuarioService;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        UsuarioService usuarioService = new UsuarioService();
        Scanner scanner = new Scanner(System.in);

        // Ejemplo básico de paginación manual
        System.out.println("=== EJEMPLO DE PAGINACIÓN BÁSICA ===\n");

        int limit = 5;  // 5 registros por página
        int offset = 0; // Comenzar desde el primero

        boolean continuar = true;

        while (continuar) {
            // Obtener página actual
            List<Usuario> pagina = usuarioService.list(limit, offset);

            System.out.println("Página actual (offset=" + offset + ", limit=" + limit + "):");
            System.out.println("-".repeat(50));

            // Mostrar usuarios
            for (Usuario usuario : pagina) {
                System.out.println(usuario);
            }

            System.out.println("\nMostrando " + pagina.size() + " de " +
                    usuarioService.getTotalUsuarios() + " usuarios");

            // Menú simple
            System.out.println("\nOpciones:");
            System.out.println("1. Siguiente página");
            System.out.println("2. Página anterior");
            System.out.println("3. Salir");
            System.out.print("Seleccione: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    if (offset + limit < usuarioService.getTotalUsuarios()) {
                        offset += limit;
                    } else {
                        System.out.println("Ya no hay más páginas.");
                    }
                    break;
                case "2":
                    if (offset - limit >= 0) {
                        offset -= limit;
                    } else if (offset > 0) {
                        offset = 0;
                    } else {
                        System.out.println("Ya estás en la primera página.");
                    }
                    break;
                case "3":
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }

        scanner.close();
        System.out.println("Programa finalizado.");
    }
}
