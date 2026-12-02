import java.util.Random;

public class Utente implements Runnable {

    private static final long IMPORTO_MASSIMO = 100L;

    private final String nome;
    private final String cognome;
    private final Random random;
    private ContoCorrente conto;
    private int numeroOperazioni;

    public Utente(String nome, String cognome) {
        this(nome, cognome, new Random());
    }

    public Utente(String nome, String cognome, Random random) {
        this.nome = nome;
        this.cognome = cognome;
        this.random = random;
    }

    @Override
    public void run() {
        for (int i = 0; i < numeroOperazioni; i++) {
            // Sceglie un numero casuale da 1 a IMPORTO_MASSIMO
            long somma = random.nextLong(1L, IMPORTO_MASSIMO + 1L);
            try {
                switch (operazioneCasuale()) {
                    case IMPOSTA -> conto.impostaSaldo(somma);
                    case DEPOSITA -> conto.deposita(somma);
                    case DETRAI -> conto.detrai(somma);
                }
            }
            catch (Exception e) {
                // ignora l'eccezione
            }
        }
    }

    public String nome() {
        return nome;
    }

    public String cognome() {
        return cognome;
    }

    public int numeroOperazioni() {
        return numeroOperazioni;
    }

    public Utente assegnaConto(ContoCorrente conto, int numeroOperazioni) {
        if (numeroOperazioni < 0) {
            throw new IllegalArgumentException("numeroOperazioni non può essere negativo");
        }

        this.conto = conto;
        this.numeroOperazioni = numeroOperazioni;

        return this;
    }

    private Movimento.Operazione operazioneCasuale() {
        Movimento.Operazione[] valori = Movimento.Operazione.values();

        return valori[random.nextInt(valori.length)];
    }
}
