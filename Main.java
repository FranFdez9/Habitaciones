import java.util.Scanner;
static Stack<int[]> historial = new Stack<>();
static Scanner sc = new Scanner(System.in);

void main() {

    //1 mover habitacion y probar si hay salidas
    //2 ? si pulsa esa tecla Todas las salidas de la habitacion (Solo se puede preguntar 3 veces)
    //# Si pulsa eso hace un retroceso en casillas de 3 pasos hacia atras(Hacer con pilas)
    //n
    // o  //E
    //s
    int[][] mapa = {
            {0,0,0,0,9},
            {0,3,0,0,8},
            {1,2,5,6,7},
            {0,4,0,10,0},
    };

    int x = 2;
    int y = 0;
    int personaje[] = {x, y};
    int ayudas = 3;
    int contadorPasillos = 1; //Empezamos en uno por que estamos ya en una.

    int[] objeto={1,3,3,2,0,0,1,0,3,0};

    historial.push(new int[] {personaje[0],personaje[1]});

    System.out.println("Estamos en la posicion (2,0)");
    System.out.println("Estoy en la habitacion: " + mapa[x][y]);


    do {
        System.out.println("Dime mocimiento cardinal o (?) para tener pista o (#) para retroceder en el camino:");
        String movimiento = sc.nextLine();

        if (movimiento.equalsIgnoreCase("?")) {
            ayudas = RecibirPista(mapa, x, y, ayudas);
            continue;
        }

        if(movimiento.equals("#")){
            retroceder(personaje);

        }
        Mirarobjetos(mapa,objeto, personaje);
        if (movimiento.equalsIgnoreCase("N")) {
            if (x - 1 >= 0 && mapa[x - 1][y] != 0) { //Compruebo que estoy dentro del mapa por arriba
                x = x - 1;
                personaje[0] = x;
                personaje[1] = y;
                System.out.println("El personaje esta en la habitacion " + mapa[personaje[0]][personaje[1]]);
                contadorPasillos++;
                historial.push(new int[]{personaje[0], personaje[1]});
            } else {
                System.out.println("No hay camino disponible");
            }

        } else if (movimiento.equalsIgnoreCase("S")) {
            if (x + 1 < mapa.length && mapa[x + 1][y] != 0) { //Comprobamos que no nos salimos por abajo
                x = x + 1;
                personaje[0] = x;
                personaje[1] = y;
                System.out.println("El personaje esta en la habitacion " + mapa[personaje[0]][personaje[1]]);
                contadorPasillos++;
                historial.push(new int[]{personaje[0], personaje[1]});
            } else {
                System.out.println("No hay camino disponible");
            }

        } else if (movimiento.equalsIgnoreCase("O")) {
            if (y - 1 >= 0 && mapa[x][y - 1] != 0) { //Comprobamos que estamos dentro de los limites por la parte izquierda
                y = y - 1;
                personaje[0] = x;
                personaje[1] = y;
                historial.push(new int[]{personaje[0], personaje[1]});
                System.out.println("El personaje esta en la habitacion " + mapa[personaje[0]][personaje[1]]);
                contadorPasillos++;
            } else {
                System.out.println("No hay camino disponible");
            }

        } else if (movimiento.equalsIgnoreCase("E")) {
            if (y + 1 < mapa[0].length && mapa[x][y + 1] != 0) { //Comprobamnos que estamos dentro de los limites por la derecha
                y = y + 1;
                personaje[0] = x;
                personaje[1] = y;
                System.out.println("El personaje esta en la habitacion " + mapa[personaje[0]][personaje[1]]);
                historial.push(new int[]{personaje[0], personaje[1]});
                contadorPasillos++;
            } else {
                System.out.println("No hay camino disponible");
            }
        }

    } while (mapa[x][y] != 9);
}


public static int RecibirPista(int[][] mapa, int x, int y, int ayudas) { //Se encarga de controlar el metodo de pistas de camino
    if (ayudas > 0) {
        System.out.print("Puedes moverte hacia: ");
        if (x - 1 >= 0 && mapa[x - 1][y] != 0) System.out.print("N ");
        if (x + 1 < mapa.length && mapa[x + 1][y] != 0) System.out.print("S ");
        if (y - 1 >= 0 && mapa[x][y - 1] != 0) System.out.print("O ");
        if (y + 1 < mapa[0].length && mapa[x][y + 1] != 0) System.out.print("E ");
        System.out.println();
        ayudas--;
        System.out.println("Te quedan " + ayudas + " ayudas.");
    } else {
        System.out.println("No hay ayudas disponibles.");
    }

    return ayudas;
}
public static void retroceder(int[] personaje){
    int retroceso;

    do {
        System.out.println("Cuanto quieres retroceder: ");
        retroceso = sc.nextInt();
        sc.nextLine();
    } while (retroceso <= 0 || retroceso >= historial.size());

    // Retrocedemos
    for (int i = 0; i < retroceso; i++) {
        historial.pop();
    }

    // Tomamos la última posición válida de la pila
    int[] posicionAnterior = historial.peek();
    personaje[0] = posicionAnterior[0];
    personaje[1] = posicionAnterior[1];

    System.out.println("Has retrocedido " + retroceso + " pasos. Ahora estás en la habitación "+ personaje[0] + "," + personaje[1]);
}
public  static void Mirarobjetos(int [][] mapa, int [] objeto,int [] personaje) {
    int valor = mapa[personaje[0]][personaje[1]] - 1;

    if (objeto[valor] == 1) {
        System.out.println("ENEMIGO CUIDADO");
    } else if (objeto[valor] == 2) {
        System.out.println("ENERGIA QUE SUERTE");
    } else if (objeto[valor] == 3) {
        System.out.println("ENERGIA Y ENEMIGO");
    } else {
        System.out.println("HABITACIÓN VACÍA");
    }
}


