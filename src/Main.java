// Java 25
void main()
{
    Timer timer = new Timer();
    Logger logger = new Logger();

    String input;
    do {
        input = IO.readln("¿Ejecutar DR1 y DR2 para n mayor a 1024? (S/N): ").trim().toUpperCase();

        if (!input.equals("S") && !input.equals("N"))
            IO.println("Entrada no válida. Por favor ingrese 'S' o 'N'.");
    }
    while (!input.equals("S") && !input.equals("N"));
    boolean ejecutarSobreRango = input.equals("S");

    int[] sizes = {64, 128, 256, 512, 1024, 2048, 4096};

    for (int n : sizes) {
        logger.print("\n=== Tamaño Matriz: " + n + " ===");

        int[][] matrizA = new int[n][n];
        int[][] matrizB = new int[n][n];

        llenarMatriz(matrizA, n);
        logger.print("Matriz A llenada.");

        llenarMatriz(matrizB, n);
        logger.print("Matriz B llenada.");

        logger.print("Ejecutando algoritmos de multiplicacion...");

        int[][] C1 = new int[n][n];
        timer.medirTiempo("Tradicional", () ->
                Multiplicaciones.multiplicacionTradicional(matrizA, matrizB, C1, n), logger);

        if (n <= 1024 || ejecutarSobreRango) {
            int[][] C2 = new int[n][n];
            timer.medirTiempo("DR1 sin optimizar", () ->
                    Multiplicaciones.multiplicacionDR1(matrizA, matrizB, C2, n), logger);

            int[][] C3 = new int[n][n];
            timer.medirTiempo("DR2 sin optimizar", () ->
                    Multiplicaciones.multiplicacionDR2(matrizA, matrizB, C3, n), logger);

            if (Arrays.deepEquals(C1, C2) && Arrays.deepEquals(C2, C3))
                logger.print("Todas las matrices son iguales. Las multiplicaciones son correctas.");
            else
                logger.print("Las matrices no son iguales.");
        }
    }
    logger.cerrar();
}

void llenarMatriz(int[][] Matriz, int n) {
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++)
            Matriz[i][j] = (int) (Math.random() * 10);
}