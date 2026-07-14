/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1;

/**
 *
 * @author anton
 */
public class ABB {
    private Nodo raiz;

    private boolean BusquedaInterna(Nodo Nodoactual, int valor) {
        if (Nodoactual == null) {
            return false;
        }

        if (Nodoactual.nodo == valor) {
            return true;
        }

        if (valor < Nodoactual.nodo) {
            return BusquedaInterna(Nodoactual.izquierda, valor);
        } else {
            return BusquedaInterna(Nodoactual.derecha, valor);
        }
    }

    public boolean Busqueda(int valor) {
        return BusquedaInterna(raiz, valor);
    }

    public int Insertar(int valor) {
        Nodo resultTemp = InsertarValor(raiz, valor);
        raiz = resultTemp;
        return valor;
    }

    private Nodo InsertarValor(Nodo Nodoactual, int valor) {
        if (Nodoactual == null) {
            Nodoactual = new Nodo(valor);
            return Nodoactual;
        } else {
            if (valor < Nodoactual.nodo) {
                Nodoactual.izquierda =
                        InsertarValor(Nodoactual.izquierda, valor);

            } else if (valor > Nodoactual.nodo) {
                Nodoactual.derecha =
                        InsertarValor(Nodoactual.derecha, valor);
            }

            return Nodoactual;
        }
    }

    public void Inorder() {
        RecorridoInorder(raiz);
        System.out.println();
    }

    private void RecorridoInorder(Nodo Nodoactual) {
        if (Nodoactual != null) {
            RecorridoInorder(Nodoactual.izquierda);
            System.out.print(Nodoactual.nodo + " ");
            RecorridoInorder(Nodoactual.derecha);
        }
    }

    public void Preorder() {
        RecorridoPreorder(raiz);
        System.out.println();
    }

    private void RecorridoPreorder(Nodo Nodoactual) {
        if (Nodoactual != null) {
            System.out.print(Nodoactual.nodo + " ");
            RecorridoPreorder(Nodoactual.izquierda);
            RecorridoPreorder(Nodoactual.derecha);
        }
    }

    public void Postorder() {
        RecorridoPostorder(raiz);
        System.out.println();
    }

    private void RecorridoPostorder(Nodo Nodoactual) {
        if (Nodoactual != null) {
            RecorridoPostorder(Nodoactual.izquierda);
            RecorridoPostorder(Nodoactual.derecha);
            System.out.print(Nodoactual.nodo + " ");
        }
    }

    public void Eliminar(int valor) {
        raiz = EliminarRecursiva(raiz, valor);
    }

    private Nodo EliminarRecursiva(Nodo Nodoactual, int valor) {
        if (Nodoactual == null) {
            return null;
        }

        if (valor < Nodoactual.nodo) {
            Nodoactual.izquierda =
                    EliminarRecursiva(Nodoactual.izquierda, valor);

        } else if (valor > Nodoactual.nodo) {
            Nodoactual.derecha =
                    EliminarRecursiva(Nodoactual.derecha, valor);

        } else {
            if (Nodoactual.izquierda == null
                    && Nodoactual.derecha == null) {
                return null;

            } else if (Nodoactual.derecha == null) {
                return Nodoactual.izquierda;

            } else if (Nodoactual.izquierda == null) {
                return Nodoactual.derecha;

            } else {
                Nodo succesor = lowest(Nodoactual.derecha);
                Nodoactual.nodo = succesor.nodo;

                Nodoactual.derecha =
                        EliminarRecursiva(
                                Nodoactual.derecha,
                                succesor.nodo
                        );
            }
        }

        return Nodoactual;
    }

    public Nodo lowest(Nodo Nodoactual) {
        while (Nodoactual.izquierda != null) {
            Nodoactual = Nodoactual.izquierda;
        }

        return Nodoactual;
    }
}