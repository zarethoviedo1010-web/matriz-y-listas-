import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;
    public class Main {
        public static void main(String[] args) {
            Scanner teclado = new Scanner(System.in);
            /*Variables para menus principales*/
            int menupri, menumatr, menulis;
            System.out.println("Bienvenidos al menu principal");
            System.out.println("""
                    1.Matrices
                    2.Listas
                    """);
            menupri = teclado.nextInt();
            switch (menupri) {
                case 1:
                    System.out.println("Bienvenido al menu de los ejercicios de matries");
                    System.out.println("""
                            1. Crear una matriz de 3x3, llenarla con números ingresados por el usuario y mostrarla
                            en pantalla.
                            2. Calcular la suma de todos los elementos de una matriz de 3x3.
                            3. Mostrar el número mayor y el menor dentro de una matriz.
                            4. Mostrar la suma de cada fila de una matriz.
                            5. Mostrar la suma de cada columna de una matriz.
                            6. Buscar un número dentro de la matriz e indicar su posición (fila y columna).
                            7. Mostrar la diagonal principal y la diagonal secundaria.
                            8. Transponer una matriz (intercambiar filas por columnas).
                            9. Multiplicar dos matrices 3x3.
                            10. Crear un sistema de notas usando una matriz (filas = estudiantes, columnas = notas)
                            y calcular el promedio por estudiante.
                            """);
                    menumatr = teclado.nextInt();
                    switch (menumatr) {
                        case 1:
                            int[][] matriz3 = new int[3][3];
                            System.out.println("A cotinuacion puede llenar una caja de informacion");
                            System.out.println("Que numeros desea ingresar tiene 9 cajones");

                            for (int i = 0; i < 3; i++) {
                                for (int j = 0; j < 3; j++) {
                                    matriz3[i][j] = teclado.nextInt();
                                }
                            }
                            for (int i = 0; i < 3; i++) {
                                for (int j = 0; j < 3; j++) {
                                    System.out.print(matriz3[i][j] + " ");
                                }
                                System.out.println();
                            }
                            break;
                        case 2:
                            int[][] matrsuma = new int[3][3];
                            int suma = 0;
                            System.out.println("A cotinuacion puede llenar una caja de informacion y se sumara");
                            System.out.println("Que numeros desea ingresar tiene 9 cajones");
                            for (int i = 0; i < 3; i++) {
                                for (int j = 0; j < 3; j++) {
                                    matrsuma[i][j] = teclado.nextInt();
                                }
                            }
                            for (int i = 0; i < 3; i++) {
                                for (int j = 0; j < 3; j++) {
                                    suma += matrsuma[i][j];
                                }
                            }
                            System.out.println("la suma fue " + suma);
                            break;
                        case 3:
                            /*Variables para el ejercicio 3*/
                            int filas, columnas;
                            System.out.println("A cotinuacion puede llenar una caja de informacion y se sabra cual es el mayor y menor");
                            System.out.println("¿De cuanto sera la caja que desea tener, ingrese las filas y luego las columnas ");
                            filas = teclado.nextInt();
                            columnas = teclado.nextInt();
                            int[][] matrma = new int[filas][columnas];

                            System.out.println("Ahora ingrese los numeros de la matriz");
                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    matrma[i][j] = teclado.nextInt();
                                }
                            }
                            int mayor = matrma[0][0], menor = matrma[0][0];
                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    if (matrma[i][j] > mayor) {
                                        mayor = matrma[i][j];
                                    }
                                    if (matrma[i][j] < menor) {
                                        menor = matrma[i][j];
                                    }
                                }
                            }
                            System.out.println("El numero menor de la matriz es " + menor);
                            System.out.println("El numero mayor de la matriz es " + mayor);
                            break;
                        case 4:
                            System.out.println("A cotinuacion puede llenar una caja de informacion y se sumara las filas");
                            System.out.println("¿De cuanto sera la caja que desea tener, ingrese las filas y luego las columnas ");
                            filas = teclado.nextInt();
                            columnas = teclado.nextInt();
                            int[][] matriz4 = new int[filas][columnas];
                            System.out.println("Ahora ingrese los numeros de la matriz");
                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    matriz4[i][j] = teclado.nextInt();
                                }
                            }
                            for (int i = 0; i < matriz4.length; i++) {
                                int suma4 = 0;
                                for (int j = 0; j < matriz4[i].length; j++) {
                                    suma4 += matriz4[i][j];
                                }
                                System.out.println("Suma de la fila " + i + ": " + suma4);
                            }
                            break;
                        case 5:
                            System.out.println("A cotinuacion puede llenar una caja de informacion y se sumara las filas");
                            System.out.println("¿De cuanto sera la caja que desea tener, ingrese las filas y luego las columnas ");
                            filas = teclado.nextInt();
                            columnas = teclado.nextInt();
                            int[][] matriz5 = new int[filas][columnas];
                            System.out.println("Ahora ingrese los numeros de la matriz");
                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    matriz5[i][j] = teclado.nextInt();
                                }
                            }
                            for (int j = 0; j < matriz5[0].length; j++) {
                                int suma5 = 0;
                                for (int i = 0; i < matriz5.length; i++) {
                                    suma5 += matriz5[i][j];
                                }
                                System.out.println("Suma de la columna " + j + ": " + suma5);
                            }
                        case 6:
                            int numerobuscado;
                            System.out.println("A cotinuacion puede llenar una caja de informacion y se sumara las filas");
                            System.out.println("¿De cuanto sera la caja que desea tener, ingrese las filas y luego las columnas ");
                            filas = teclado.nextInt();
                            columnas = teclado.nextInt();
                            int[][] matriz6 = new int[filas][columnas];
                            System.out.println("Ahora ingrese los numeros de la matriz");
                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    matriz6[i][j] = teclado.nextInt();
                                }
                            }
                            System.out.println("indique el numero quedesea buscar");
                            numerobuscado = teclado.nextInt();
                            for (int i = 0; i < matriz6.length; i++) {
                                for (int j = 0; j < matriz6[i].length; j++) {
                                    if (matriz6[i][j] == numerobuscado) {
                                        System.out.println("Encontrado en fila: " + i + " columna: " + j);
                                    }
                                }
                            }
                            System.out.println("El número no está en la matriz");
                        case 7:
                            System.out.println("A cotinuacion puede llenar una caja de informacion y saber las diagonales");
                            int[][] matriz = {
                                    {1, 2, 3},
                                    {4, 5, 6},
                                    {7, 8, 9}
                            };
                            System.out.println("Diagonal principal:");
                            for (int i = 0; i < matriz.length; i++) {
                                System.out.print(matriz[i][i] + " ");
                            }

                            System.out.println("\nDiagonal secundaria:");
                            for (int i = 0; i < matriz.length; i++) {
                                System.out.print(matriz[i][matriz.length - 1 - i] + " ");
                            }
                            break;
                        case 8:
                            System.out.println("A cotinuacion puede llenar una caja de informacion y se sumara las filas");
                            System.out.println("¿De cuanto sera la caja que desea tener, ingrese las filas y luego las columnas ");
                            filas = teclado.nextInt();
                            columnas = teclado.nextInt();
                            int[][] matriz8 = new int[filas][columnas];
                            System.out.println("Ahora ingrese los numeros de la matriz");
                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    matriz8[i][j] = teclado.nextInt();
                                }
                            }
                            System.out.println("Matriz original:");
                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    System.out.print(matriz8[i][j] + " ");
                                }
                                System.out.println();
                            }
                            int[][] transpuesta = new int[columnas][filas];

                            for (int i = 0; i < filas; i++) {
                                for (int j = 0; j < columnas; j++) {
                                    transpuesta[j][i] = matriz8[i][j];
                                }
                            }
                            System.out.println("Matriz transpuesta:");
                            for (int i = 0; i < columnas; i++) {
                                for (int j = 0; j < filas; j++) {
                                    System.out.print(transpuesta[i][j] + " ");
                                }
                                System.out.println();
                            }
                            break;
                        case 9:
                            int[][] A = {
                                    {1, 2, 3},
                                    {4, 5, 6},
                                    {7, 8, 9}
                            };

                            int[][] B = {
                                    {9, 8, 7},
                                    {6, 5, 4},
                                    {3, 2, 1}
                            };
                            int[][] multiplicacion = new int[3][3];
                            for (int i = 0; i < 3; i++) {
                                for (int j = 0; j < 3; j++) {
                                    multiplicacion[i][j] = 0;
                                    for (int k = 0; k < 3; k++) {
                                        multiplicacion[i][j] += A[i][k] * B[k][j];
                                    }
                                }
                            }
                            System.out.println("Matriz resultado:");
                            for (int i = 0; i < 3; i++) {
                                for (int j = 0; j < 3; j++) {
                                    System.out.print(multiplicacion[i][j] + " ");
                                }
                                System.out.println();
                            }
                            break;
                        case 10:
                            int estudiantes, notas;
                            System.out.println("Notas de los estudiantes");
                            System.out.println("¿De cuanto sera la caja que desea tener, ingrese los estudiantes y luego las notas ");
                            estudiantes = teclado.nextInt();
                            notas = teclado.nextInt();
                            double[][] matriznotas = new double[estudiantes][notas];
                            System.out.println("Ahora ingrese los numeros de la matriz");
                            for (int i = 0; i < estudiantes; i++) {
                                System.out.println("Estudiante " + (i + 1));
                                for (int j = 0; j < notas; j++) {
                                    matriznotas[i][j] = teclado.nextDouble();
                                }
                            }
                            for (int i = 0; i < estudiantes; i++) {
                                double sumaestu = 0;
                                for (int j = 0; j < notas; j++) {
                                    sumaestu += matriznotas[i][j];
                                }
                                double promedio = sumaestu / notas;
                                System.out.println("Promedio del estudiante " + (i + 1) + ": " + promedio);
                            }
                            break;
                    }
                case 2:
                    System.out.println("Bienvenido al menu de los ejercicios de listas");
                    System.out.println("""
                             1. Crear un ArrayList de enteros, agregar 50 números aleatorios entre (1-50) y
                            mostrarlos.
                            2. Calcular la suma de los elementos de la lista.
                            3. Mostrar el número mayor de la lista.
                            4. Buscar un número en la lista e indicar si existe.
                            5. Eliminar un elemento específico de la lista.
                            6. Ordenar la lista de menor a mayor (Sin funciones).
                            7. Contar cuántos números son pares dentro de la lista.
                            8. Crear un CRUD básico usando ArrayList (agregar, listar, eliminar, actualizar).
                            9. Crear una lista de objetos (ej: Estudiante con nombre y nota) y mostrar los datos.
                            """);
                    menulis = teclado.nextInt();
                    switch (menulis) {
                        case 1:
                            ArrayList<Integer> lista = new ArrayList<>();
                            Random random = new Random();

                            for (int i = 0; i < 50; i++) {
                                int numero = random.nextInt(50) + 1; // 1 a 50
                                lista.add(numero);
                            }

                            System.out.println("Números generados:");
                            for (int num : lista) {
                                System.out.print(num + " ");
                            }
                            break;
                        case 2:
                            int sumali = 0;
                            ArrayList<Integer> lista2 = new ArrayList<>();
                            Random random2 = new Random();

                            for (int i = 0; i < 50; i++) {
                                int numero = random2.nextInt(50) + 1;
                                lista2.add(numero);
                                sumali += numero;
                            }

                            System.out.println("Números generados:");
                            for (int num : lista2) {
                                System.out.print(num + " ");
                            }

                            System.out.println("La suma de los elementos es: " + sumali);
                        break;
                        case 3:

                            ArrayList<Integer> lista3 = new ArrayList<>();
                            Random random3 = new Random();

                            for (int i = 0; i < 50; i++) {
                                int numero = random3.nextInt(50) + 1; // 1 a 50
                                lista3.add(numero);
                            }

                            System.out.println("Números generados:");
                            for (int num : lista3) {
                                System.out.print(num + " ");
                            }
                            int mayor = lista3.get(0);
                            for (int num : lista3) {
                                if (num > mayor) {
                                    mayor = num;
                                }
                            }

                            System.out.println("El número mayor es: " + mayor);
                        case 4:
                            ArrayList<Integer> lista4 = new ArrayList<>();
                            int buscar = 25;
                            boolean encontrado = false;

                            for (int num : lista4) {
                                if (num == buscar) {
                                    encontrado = true;
                                    break;
                                }
                            }

                            if (encontrado) {
                                System.out.println("El número sí existe en la lista");
                            } else {
                                System.out.println("El número NO existe en la lista");
                            }
                        case 5:
                            ArrayList<Integer> lista5 = new ArrayList<>();

                            lista5.add(10);
                            lista5.add(20);
                            lista5.add(30);
                            lista5.add(40);

                            int eliminar = 30;

                            lista5.remove(Integer.valueOf(eliminar));

                            System.out.println("Lista final: " + lista5);
                        break;
                        case 6:
                            ArrayList<Integer> lista6 = new ArrayList<>();

                            lista6.add(5);
                            lista6.add(2);
                            lista6.add(9);
                            lista6.add(1);
                            lista6.add(7);

                            for (int i = 0; i < lista6.size() - 1; i++) {
                                for (int j = 0; j < lista6.size() - 1 - i; j++) {

                                    if (lista6.get(j) > lista6.get(j + 1)) {
                                        int temp = lista6.get(j);
                                        lista6.set(j, lista6.get(j + 1));
                                        lista6.set(j + 1, temp);
                                    }

                                }
                            }

                            System.out.println("Lista ordenada: " + lista6);
                        break;
                        case 7:
                            ArrayList<Integer> lista7 = new ArrayList<>();
                            System.out.print("Cuantos numeros quieres ingresar? ");
                            int n = teclado.nextInt();

                            // Llenar la lista
                            for (int i = 0; i < n; i++) {
                                System.out.print("Ingresa un numero: ");
                                int num = teclado.nextInt();
                                lista7.add(num);
                            }

                            //  Contar pares
                            int contadorPares = 0;

                            for (int num : lista7) {
                                if (num % 2 == 0) {
                                    contadorPares++;
                                }
                            }

                            //Mostrar lista y resultado
                            System.out.println("Lista ingresada: " + lista7);
                            System.out.println("Cantidad de números pares: " + contadorPares);

                        case 8:
                            ArrayList<Integer> lista8 = new ArrayList<>();
                                int opcion;
                                    do {
                                        System.out.println("MENU CRUD");
                                        System.out.println("1. Agregar");
                                        System.out.println("2. Listar");
                                        System.out.println("3. Eliminar");
                                        System.out.println("4. Actualizar");
                                        System.out.println("5. Salir");
                                        System.out.print("Elige una opcion: ");
                                        opcion = teclado.nextInt();

                                        switch (opcion) {
                                            // AGREGAR
                                            case 1:
                                                System.out.print("Ingresa un numero: ");
                                                int num = teclado.nextInt();
                                                lista8.add(num);
                                                System.out.println("Agregado correctamente.");
                                                break;

                                            // LISTAR
                                            case 2:
                                                System.out.println("Lista:");
                                                for (int i = 0; i < lista8.size(); i++) {
                                                    System.out.println(i + ": " + lista8.get(i));
                                                }
                                                break;

                                            // ELIMINAR
                                            case 3:
                                                System.out.print("Ingresa el numero a eliminar: ");
                                                int elimi=teclado.nextInt();

                                                if (lista8.contains(elimi)) {
                                                    lista8.remove(Integer.valueOf(elimi));
                                                    System.out.println("Eliminado correctamente.");
                                                } else {
                                                    System.out.println("El numero no existe.");
                                                }
                                                break;

                                            // ACTUALIZAR
                                            case 4:
                                                System.out.print("Ingresa la posicion a actualizar: ");
                                                int pos =teclado.nextInt();

                                                if (pos >= 0 && pos < lista8.size()) {
                                                    System.out.print("Ingresa el nuevo valor: ");
                                                    int nuevo = teclado.nextInt();
                                                    lista8.set(pos, nuevo);
                                                    System.out.println("Actualizado correctamente.");
                                                } else {
                                                    System.out.println("Posicion invalida.");
                                                }
                                                break;

                                            case 5:
                                                System.out.println("Saliendo...");
                                                break;

                                            default:
                                                System.out.println("Opcion invalida.");
                                        }

                                    } while (opcion != 5);
                                    teclado.close();
                        break;
                    }
                break;
            }
        }
    }