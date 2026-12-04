import java.io.*;
import java.net.*;
import java.util.*;

public class Cliente4EnRaya {

    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);

            boolean salir = false;

            while (!salir) {
                System.out.println(in.readLine()); // NUEVA

                boolean fin = false;

                while (!fin) {
                    String msg = in.readLine();

                    if (msg.equals("TURNO")) {
                        System.out.print("Columna (0-7): ");
                        out.println(sc.nextInt());
                    } else if (msg.equals("GANASTE") || msg.equals("PERDISTE")) {
                        System.out.println(msg);
                        fin = true;
                    } else {
                        System.out.println(msg);
                    }
                }

                String marcador = in.readLine(); // MARCADOR
                System.out.println("Marcador -> " + marcador.replace("MARCADOR", ""));

                in.readLine(); // OTRA

                System.out.print("¿Otra partida? (SI/NO): ");
                String resp = sc.next();
                out.println(resp);

                if (resp.equalsIgnoreCase("NO")) salir = true;
            }

            s.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
