package org.example.services;



import org.example.models.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

    public class UsuarioService {

        private List<Usuario> usuarios;

        public UsuarioService() {
            this.usuarios = new ArrayList<>();
            inicializarUsuarios();
        }

        // Método para inicializar usuarios de prueba
        private void inicializarUsuarios() {
            for (int i = 1; i <= 50; i++) {
                usuarios.add(new Usuario(
                        "Usuario " + i,
                        "usuario" + i + "@correo.com",
                        "pass" + i,
                        "Dirección " + i,
                        "Ciudad " + (i % 5 + 1),
                        "Departamento " + (i % 3 + 1),
                        i % 2 == 0 ? "Activo" : "Inactivo",
                        "300-555-" + String.format("%04d", i),
                        "DOC-" + String.format("%04d", i),
                        i
                ));
            }
        }

        /**
         * Método para listar usuarios con paginación
         * @param limit Cantidad de registros por página
         * @param offset Desde qué registro empezar
         * @return Lista de usuarios para la página actual
         */
        public List<Usuario> list(int limit, int offset) {
            // Controlar offset negativo
            if (offset < 0) {
                offset = 0;
            }

            // Controlar que offset no sea mayor que el tamaño de la lista
            if (offset >= usuarios.size()) {
                return new ArrayList<>();
            }

            // Calcular el índice final
            int end = Math.min(offset + limit, usuarios.size());

            // Retornar la sublista
            return new ArrayList<>(usuarios.subList(offset, end));
        }

        /**
         * Obtiene el total de usuarios
         * @return Número total de usuarios
         */
        public int getTotalUsuarios() {
            return usuarios.size();
        }

        /**
         * Muestra el menú de paginación
         */
        public void mostrarMenuPaginacion() {
            Scanner scanner = new Scanner(System.in);
            int limit = 10; // Registros por página
            int offset = 0; // Registro inicial
            int totalPaginas = (int) Math.ceil((double) getTotalUsuarios() / limit);
            int paginaActual = 1;

            while (true) {
                System.out.println("\n=== SISTEMA DE PAGINACIÓN DE USUARIOS ===");
                System.out.println("Página " + paginaActual + " de " + totalPaginas);
                System.out.println("Registros " + (offset + 1) + " - " +
                        Math.min(offset + limit, getTotalUsuarios()) +
                        " de " + getTotalUsuarios());
                System.out.println("=".repeat(50));

                // Mostrar usuarios de la página actual
                List<Usuario> pagina = list(limit, offset);

                if (pagina.isEmpty()) {
                    System.out.println("No hay usuarios para mostrar.");
                } else {
                    // Encabezado de la tabla
                    System.out.println("ID   | NOMBRE           | CORREO               | ESTADO    | CIUDAD");
                    System.out.println("-".repeat(60));

                    // Mostrar cada usuario
                    for (Usuario usuario : pagina) {
                        System.out.printf("%-4d | %-15s | %-20s | %-9s | %-10s%n",
                                usuario.getId(),
                                usuario.getNombre(),
                                usuario.getCorreo(),
                                usuario.getEstado(),
                                usuario.getCiudad());
                    }
                }

                System.out.println("\n=== OPCIONES ===");
                System.out.println("1. Siguiente página");
                System.out.println("2. Página anterior");
                System.out.println("3. Ir a página específica");
                System.out.println("4. Cambiar cantidad por página (actual: " + limit + ")");
                System.out.println("5. Ver detalles de un usuario");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");

                try {
                    int opcion = Integer.parseInt(scanner.nextLine());

                    switch (opcion) {
                        case 1: // Siguiente página
                            if (offset + limit < getTotalUsuarios()) {
                                offset += limit;
                                paginaActual++;
                            } else {
                                System.out.println("Ya estás en la última página.");
                            }
                            break;

                        case 2: // Página anterior
                            if (offset - limit >= 0) {
                                offset -= limit;
                                paginaActual--;
                            } else if (offset > 0) {
                                offset = 0;
                                paginaActual = 1;
                            } else {
                                System.out.println("Ya estás en la primera página.");
                            }
                            break;

                        case 3: // Ir a página específica
                            System.out.print("Ingrese número de página (1-" + totalPaginas + "): ");
                            int numPagina = Integer.parseInt(scanner.nextLine());
                            if (numPagina >= 1 && numPagina <= totalPaginas) {
                                offset = (numPagina - 1) * limit;
                                paginaActual = numPagina;
                            } else {
                                System.out.println("Número de página inválido.");
                            }
                            break;

                        case 4: // Cambiar cantidad por página
                            System.out.print("Ingrese nueva cantidad por página (1-50): ");
                            int nuevoLimit = Integer.parseInt(scanner.nextLine());
                            if (nuevoLimit >= 1 && nuevoLimit <= 50) {
                                limit = nuevoLimit;
                                totalPaginas = (int) Math.ceil((double) getTotalUsuarios() / limit);
                                offset = 0;
                                paginaActual = 1;
                            } else {
                                System.out.println("Cantidad inválida. Debe estar entre 1 y 50.");
                            }
                            break;

                        case 5: // Ver detalles de un usuario
                            System.out.print("Ingrese el ID del usuario a ver: ");
                            int idUsuario = Integer.parseInt(scanner.nextLine());
                            Usuario usuarioDetalle = buscarUsuarioPorId(idUsuario);
                            if (usuarioDetalle != null) {
                                System.out.println("\n=== DETALLES DEL USUARIO ===");
                                System.out.println(usuarioDetalle.toStringDetallado());
                            } else {
                                System.out.println("Usuario no encontrado.");
                            }
                            System.out.print("Presione Enter para continuar...");
                            scanner.nextLine();
                            break;

                        case 0: // Salir
                            System.out.println("Saliendo del sistema...");
                            scanner.close();
                            return;

                        default:
                            System.out.println("Opción inválida. Intente de nuevo.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Error: Debe ingresar un número válido.");
                }
            }
        }

        /**
         * Busca un usuario por ID
         * @param id ID del usuario a buscar
         * @return Usuario encontrado o null
         */
        private Usuario buscarUsuarioPorId(int id) {
            for (Usuario usuario : usuarios) {
                if (usuario.getId() == id) {
                    return usuario;
                }
            }
            return null;
        }
    }

