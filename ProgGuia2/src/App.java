import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.HashSet;

public class App {

    public static void main(String[] args) throws Exception {
        //Seccion 1 - Ejercicio 1.1 Matrices.
        
        //Intanciamos una Matriz (Array).
        int matriz [] = new int[5];

        //Asignamos un valor a cada indice.
        matriz[0] = 0;
        matriz[1] = 1;
        matriz[2] = 2;
        matriz[3] = 3;
        matriz[4] = 4;

        //Cambiamos el valor al tercer elemento.
        matriz[2] = 10;

        //Asignamos el ultimo elemento a una variable.
        int ultimoElemento = matriz[matriz.length - 1];
        System.out.println("El ultimo elemento es: " + ultimoElemento);


        //Seccion 1 - Ejercicio 1.2 Matrices.
        String nombres [] = {"Tomas", "Gero", "Pablito", "Su mujer" };
        //Imprimimos el array desordenado.
        System.out.println("Array desordenado: " + Arrays.toString(nombres));        
        
        //Ordenamiento por orden alfabetico con el ordenamiento burbuja.
        Arrays.sort(nombres);
        System.out.println("Array ordenado: " + Arrays.toString(nombres));

        //Busqueda de un elemento mediante la busqueda binaria.
        int indice = Arrays.binarySearch(nombres, "Pablito");
        System.out.println("El nombre 'Pablito' se encuentra en el indice: " + indice);

        //Seccion 2 - Ejercicio 2.1 Listas.
        ArrayList<String> listaNombres = new ArrayList<>();

        //Agregamos elementos a la lista.
        listaNombres.add("Tomas");
        listaNombres.add("Gero");
        listaNombres.add("Pablito");

        //Imprimimos la lista.
        System.out.println("Lista de nombres: " + listaNombres);

        //Actualizamos el valor del segundo elemento.
        listaNombres.set(1, "Geronimo");

        //Recuperamos el primer valor de la lista y lo imprimimos.
        String primerNombre = listaNombres.get(0);
        System.out.println("El primer nombre de la lista es: " + primerNombre);
    
        //Eliminamos el ultimo elemento de la lista.
        listaNombres.remove(listaNombres.size() - 1);
        System.out.println("Lista de nombres actualizada: " + listaNombres);
    
        //Seccion 2 - Ejercicio 2.2 Listas.
        //Creamos una lista inmutable.

        List<String> listaInmutable = List.of("Papa", "Chaucha", "Cebolla");
        System.out.println("Lista inmutable: " + listaInmutable);
        //Intentamos agregar un elemento a la lista inmutable (esto generara una excepcion).
        try {
            listaInmutable.add("Tomate");
        } catch (UnsupportedOperationException e) {
            System.out.println("No se puede agregar un elemento a una lista inmutable.");
        }

        //Creamos una lista mutable a partir de la lista inmutable.
        LinkedList<String> listaMutable = new LinkedList<>(listaInmutable);

        //Agregamos valores a la lista mutable.
        listaMutable.add("Peperina");
        System.out.println("Lista mutable: " + listaMutable);

        //Seccion 3 - Conjuntos y Colecciones Deque.
        //Ejercicio 3.1 Unicidad en Sets.
        HashSet<Integer> conjuntoNumeros = new HashSet<>();

        //Agregamos el mismo elemento al conjunto.
        conjuntoNumeros.add(1);
        conjuntoNumeros.add(1);
        conjuntoNumeros.add(1);

        int tamañoConjunto = conjuntoNumeros.size();
        System.out.println("El tamaño del conjunto es: " + tamañoConjunto);

        boolean contieneElemento = conjuntoNumeros.contains(2);
        System.out.println("El conjunto contiene el elemento 2: " + contieneElemento);

        conjuntoNumeros.add(2);
        System.out.println("Conjunto después de agregar el elemento '2': " + conjuntoNumeros);
        conjuntoNumeros.remove(1);
        System.out.println("Conjunto después de eliminar el elemento '1': " + conjuntoNumeros);
    
        //Ejercicio 3.2 Cola.
        
    }   
}
