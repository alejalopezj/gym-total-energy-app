package com.gymtotalenergy.conexion.vista;

import com.gymtotalenergy.conexion.dao.SocioDAO;
import com.gymtotalenergy.conexion.modelo.Socio;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SocioDAO socioDAO = new SocioDAO();
        int opcion = 0;

        do {
            System.out.println("\n==========================================");
            System.out.println("   GYM TOTAL ENERGY - GESTIÓN DE SOCIOS   ");
            System.out.println("==========================================");
            System.out.println("1. Registrar nuevo socio (Insertar)");
            System.out.println("2. Listar todos los socios (Consultar)");
            System.out.println("3. Actualizar membresía de socio (Actualizar)");
            System.out.println("4. Eliminar socio por documento (Eliminar)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1:
                    System.out.println("\n--- REGISTRO DE SOCIO ---");
                    System.out.print("Documento: ");
                    String doc = scanner.nextLine();
                    System.out.print("Nombre completo: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Correo electrónico: ");
                    String correo = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = scanner.nextLine();
                    System.out.print("Tipo de membresía (Mensual/Trimestral/Anual): ");
                    String membresia = scanner.nextLine();

                    Socio nuevoSocio = new Socio(doc, nombre, correo, tel, membresia, "Activo");
                    if (socioDAO.registrarSocio(nuevoSocio)) {
                        System.out.println("✅ Socio registrado correctamente en la base de datos.");
                    } else {
                        System.out.println("❌ No se pudo registrar el socio.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- LISTADO DE SOCIOS ---");
                    List<Socio> socios = socioDAO.listarSocios();
                    if (socios.isEmpty()) {
                        System.out.println("No hay socios registrados.");
                    } else {
                        for (Socio s : socios) {
                            System.out.println("ID: " + s.getIdSocio() + " | Doc: " + s.getDocumento() +
                                    " | Nombre: " + s.getNombreCompleto() + " | Membresía: " + s.getTipoMembresia() +
                                    " | Estado: " + s.getEstado());
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- ACTUALIZAR MEMBRESÍA ---");
                    System.out.print("Ingrese el documento del socio a modificar: ");
                    String docActualizar = scanner.nextLine();
                    System.out.print("Nuevo tipo de membresía: ");
                    String nuevaMembresia = scanner.nextLine();
                    System.out.print("Nuevo estado (Activo/Inactivo): ");
                    String nuevoEstado = scanner.nextLine();

                    if (socioDAO.actualizarMembresiaSocio(docActualizar, nuevaMembresia, nuevoEstado)) {
                        System.out.println("✅ Datos del socio actualizados correctamente.");
                    } else {
                        System.out.println("❌ No se encontró un socio con ese documento.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- ELIMINAR SOCIO ---");
                    System.out.print("Ingrese el documento del socio a eliminar: ");
                    String docEliminar = scanner.nextLine();

                    if (socioDAO.eliminarSocio(docEliminar)) {
                        System.out.println("✅ Socio eliminado de la base de datos.");
                    } else {
                        System.out.println("❌ No se pudo eliminar (verifique el documento).");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema Gym Total Energy...");
                    break;

                default:
                    System.out.println("⚠️ Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}
