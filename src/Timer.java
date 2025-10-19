public class Timer
{
    public void medirTiempo(String nombre, Runnable metodo, Logger logger)
    {
        long inicio = System.nanoTime();
        metodo.run();
        long fin = System.nanoTime();

        long duracion = fin - inicio;
        long ms = duracion / 1000000;
        String tiempo = formatTiempo(ms);

        if (logger != null)
            logger.print(String.format("[%s] Tiempo de ejecución: %dms (%s)", nombre, ms, tiempo));
        else
            IO.println(String.format("[%s] Tiempo de ejecución: %dms (%s)", nombre, ms, tiempo));
    }

    private static String formatTiempo(long ms)
    {
        long totalSeg = ms / 1000;

        long horas = totalSeg / 3600;
        long minutos = (totalSeg % 3600) / 60;
        long segundos = totalSeg % 60;

        String tiempo;
        if (horas > 0)
            tiempo = String.format("%dh %dm %ds", horas, minutos, segundos);
        else if (minutos > 0)
            tiempo = String.format("%dm %ds", minutos, segundos);
        else if (segundos > 0)
            tiempo = String.format("%d.%03ds", segundos, ms % 1000);
        else
            tiempo = String.format("%dms", ms);

        return tiempo;
    }
}
