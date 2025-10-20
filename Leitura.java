// Arthur Henrique de Melo Almeida 2706920

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Leitura {

    private static Leitura leituraUnic;

    private Leitura() {}

    public static Leitura geraLeitura() {
        if (leituraUnic == null) {
            leituraUnic = new Leitura();
        }
        return leituraUnic;
    }

    public String entDados(String rotulo) {
        System.out.print(rotulo);
        InputStreamReader tec = new InputStreamReader(System.in);
        BufferedReader buff = new BufferedReader(tec);
        String ret = "";
        try {
            ret = buff.readLine();
        } catch (IOException ioe) {
            System.out.println("\nERRO de entrada de dados.");
        }
        return ret;
    }
}