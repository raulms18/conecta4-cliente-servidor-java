import java.io.*;
import java.net.*;
import java.util.*;

public class Servidor4EnRaya {

    static char[][] tablero = new char[6][8];
    static int victorias = 0;
    static int derrotas = 0;
    static Random r = new Random();

    public static void main(String[] args) {
        try {
            ServerSocket servidor = new ServerSocket(5000);
            System.out.println("Servidor iniciado...");

            Socket cliente = servidor.accept();
            System.out.println("Cliente conectado");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(cliente.getInputStream()));
            PrintWriter out = new PrintWriter(cliente.getOutputStream(), true);

            boolean salir = false;

            while (!salir) {
                iniciarTablero();
                out.println("NUEVA");

                boolean fin = false;

                while (!fin) {
                    out.println(mostrarTablero());
                    out.println("TURNO");

                    int col = Integer.parseInt(in.readLine());

                    if (!ponerFicha(col, 'X')) continue;

                    if (ganar('X')) {
                        victorias++;
                        out.println(mostrarTablero());
                        out.println("GANASTE");
                        fin = true;
                        break;
                    }

                    jugarServidor();

                    if (ganar('O')) {
                        derrotas++;
                        out.println(mostrarTablero());
                        out.println("PERDISTE");
                        fin = true;
                    }
                }

                out.println("MARCADOR " + victorias + " " + derrotas);
                out.println("OTRA");

                String resp = in.readLine();
                if (resp.equalsIgnoreCase("NO")) salir = true;
            }

            cliente.close();
            servidor.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void iniciarTablero() {
        for (int i = 0; i < 6; i++)
            for (int j = 0; j < 8; j++)
                tablero[i][j] = '.';
    }

    static boolean ponerFicha(int col, char f) {
        if (col < 0 || col > 7) return false;
        for (int i = 5; i >= 0; i--) {
            if (tablero[i][col] == '.') {
                tablero[i][col] = f;
                return true;
            }
        }
        return false;
    }

    static void jugarServidor() {
        int col;
        do {
            col = r.nextInt(8);
        } while (!ponerFicha(col, 'O'));
    }

    static boolean ganar(char f) {
        // Horizontal
        for (int i = 0; i < 6; i++)
            for (int j = 0; j < 5; j++)
                if (tablero[i][j] == f && tablero[i][j+1] == f &&
                        tablero[i][j+2] == f && tablero[i][j+3] == f)
                    return true;

        // Vertical
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 8; j++)
                if (tablero[i][j] == f && tablero[i+1][j] == f &&
                        tablero[i+2][j] == f && tablero[i+3][j] == f)
                    return true;

        // Diagonal \
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 5; j++)
                if (tablero[i][j] == f && tablero[i+1][j+1] == f &&
                        tablero[i+2][j+2] == f && tablero[i+3][j+3] == f)
                    return true;

        // Diagonal /
        for (int i = 3; i < 6; i++)
            for (int j = 0; j < 5; j++)
                if (tablero[i][j] == f && tablero[i-1][j+1] == f &&
                        tablero[i-2][j+2] == f && tablero[i-3][j+3] == f)
                    return true;

        return false;
    }

    static String mostrarTablero() {
        String s = "";
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 8; j++)
                s += tablero[i][j] + " ";
            s += "\n";
        }
        s += "0 1 2 3 4 5 6 7\n";
        return s;
    }
}
