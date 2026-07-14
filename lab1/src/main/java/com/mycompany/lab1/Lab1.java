/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab1;

/**
 *
 * @author anton
 */
public class Lab1 {

public static void main(String[] args) throws Exception {

        ABB arbol = new ABB();

        // Arbol predeterminado
        arbol.Insertar(500);
        arbol.Insertar(225);
        arbol.Insertar(800);
        arbol.Insertar(146);
        arbol.Insertar(399);
        arbol.Insertar(601);
        arbol.Insertar(862);
        arbol.Insertar(4);
        arbol.Insertar(300);
        arbol.Insertar(815);
        arbol.Insertar(888);

        int opcion;

        do {
            System.out.println();
            System.out.println("===== ARBOL BINARIO DE BUSQUEDA =====");
            System.out.println("1. Insertar un ID");
            System.out.println("2. Buscar un ID");
            System.out.println("3. Mostrar recorridos");
            System.out.println("4. Eliminar un ID");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese el ID que desea insertar: ");
                    int valorInsertar = leerEntero();

                    if (arbol.Busqueda(valorInsertar)) {
                        System.out.println(
                            "El ID " + valorInsertar
                            + " ya se encuentra registrado."
                        );
                    } else {
                        arbol.Insertar(valorInsertar);

                        System.out.println(
                            "El ID " + valorInsertar
                            + " fue insertado correctamente."
                        );
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el ID que desea buscar: ");
                    int valorBuscar = leerEntero();

                    if (arbol.Busqueda(valorBuscar)) {
                        System.out.println(
                            "El ID " + valorBuscar
                            + " fue encontrado."
                        );
                    } else {
                        System.out.println(
                            "El ID " + valorBuscar
                            + " no fue encontrado."
                        );
                    }
                    break;

                case 3:
                    System.out.println();
                    System.out.print("Preorden: ");
                    arbol.Preorder();

                    System.out.print("Inorden: ");
                    arbol.Inorder();

                    System.out.print("Postorden: ");
                    arbol.Postorder();
                    break;

                case 4:
                    System.out.print("Ingrese el ID que desea eliminar: ");
                    int valorEliminar = leerEntero();

                    if (arbol.Busqueda(valorEliminar)) {
                        arbol.Eliminar(valorEliminar);

                        System.out.println(
                            "El ID " + valorEliminar
                            + " fue eliminado correctamente."
                        );
                    } else {
                        System.out.println(
                            "El ID " + valorEliminar
                            + " no existe en el arbol."
                        );
                    }
                    break;

                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 5);
    }

    public static int leerEntero() throws Exception {

        int caracter;
        int numero = 0;
        boolean negativo = false;

        do {
            caracter = System.in.read();
        } while (
            caracter == '\n'
            || caracter == '\r'
            || caracter == ' '
        );

        if (caracter == '-') {
            negativo = true;
            caracter = System.in.read();
        }

        while (caracter >= '0' && caracter <= '9') {
            numero = numero * 10 + (caracter - '0');
            caracter = System.in.read();
        }

        if (negativo) {
            numero = -numero;
        }

        return numero;
    }
}
