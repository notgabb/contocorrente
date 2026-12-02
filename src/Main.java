import java.util.ArrayList;
import java.util.List;

public class Main {

    public static final int NUMERO_OPERAZIONI = 10;

    public static void main(String[] args) {
        Utente u1 = new Utente("Alessandro", "Moretti");
        Utente u2 = new Utente("Giulia", "Ferraro");
        Utente u3 = new Utente("Matteo", "Lombardi");
        Utente u4 = new Utente("Roberto", "Giuliani");
        Utente u5 = new Utente("Lorenzo", "Marchetti");

        ContoCorrente conto1 = new ContoCorrente("conto1", u1, u2, u3);
        ContoCorrente conto2 = new ContoCorrente("conto2", u4, u5);

        List<Thread> thread = new ArrayList<>();
        thread.add(avvia(u1, conto1));
        thread.add(avvia(u2, conto1));
        thread.add(avvia(u3, conto1));
        thread.add(avvia(u4, conto2));
        thread.add(avvia(u5, conto2));

        for (Thread t : thread) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        conto1.stampaMovimenti();
        conto2.stampaMovimenti();
    }

    private static Thread avvia(Utente utente, ContoCorrente conto) {
        Thread t = new Thread(utente.assegnaConto(conto, NUMERO_OPERAZIONI), utente.nome());
        t.start();

        return t;
    }
}
