import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger
{
    private PrintWriter writer;

    public Logger() {
        try {
            writer = new PrintWriter(new FileWriter("output.txt"));
        } catch (IOException e) {
            System.err.println("Error al inicializar el Logger: " + e.getMessage());
        }
    }

    public void print(String mensaje) {
        IO.println(mensaje);

        if (writer != null) {
            writer.println(mensaje);
            writer.flush();
        }
    }

    public void cerrar() {
        if (writer != null)
            writer.close();
    }
}
