import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import java.util.concurrent.Semaphore;

public class ContoCorrente {

    // Il saldo può essere usato da un utente alla volta
    // Mantieni l'ordine di richiesta
    private final Semaphore semaphore = new Semaphore(1, true);

    private final String nome;
    private final Utente[] proprietari;
    private final List<Movimento> movimenti;
    private long saldo;

    public ContoCorrente(Utente... proprietari) {
        this("conto", proprietari);
    }

    public ContoCorrente(String nome, Utente... proprietari) {
        this.nome = nome;
        this.proprietari = proprietari.clone();
        this.movimenti = new ArrayList<>();
    }

    public String nome() {
        return nome;
    }

    public Utente[] proprietari() {
        return proprietari.clone();
    }

    public long saldo() {
        semaphore.acquireUninterruptibly();
        try {
            return saldo;
        } finally {
            semaphore.release();
        }
    }

    public List<Movimento> movimenti() {
        semaphore.acquireUninterruptibly();
        try {
            return List.copyOf(movimenti);
        } finally {
            semaphore.release();
        }
    }

    public void impostaSaldo(long saldo) {
        semaphore.acquireUninterruptibly();
        try {
            this.saldo = saldo;
            movimenti.add(new Movimento(saldo, Movimento.Operazione.IMPOSTA));
        } finally {
            semaphore.release();
        }
    }

    public void deposita(long quantita) {
        semaphore.acquireUninterruptibly();
        try {
            saldo += quantita;
            movimenti.add(new Movimento(saldo, Movimento.Operazione.DEPOSITA));
        } finally {
            semaphore.release();
        }
    }

    public void detrai(long quantita) {
        semaphore.acquireUninterruptibly();
        try {
            if (quantita > saldo) {
                throw new IllegalArgumentException("Non hai abbastanza soldi!");
            }

            saldo -= quantita;
            movimenti.add(new Movimento(saldo, Movimento.Operazione.DETRAI));
        } finally {
            semaphore.release();
        }
    }

    public void stampaMovimenti(Path file) {
        semaphore.acquireUninterruptibly();
        try {
            String report = Reporter.costruisciReport(this, movimenti, saldo);

            System.out.println(report);
            Reporter.salvaSuFile(file, report);
        } finally {
            semaphore.release();
        }
    }

    public void stampaMovimenti() {
        stampaMovimenti(fileDiDefault());
    }

    private Path fileDiDefault() {
        return Path.of("movimenti-" + nome + ".txt");
    }

    public String nomiCorrentisti() {
        StringJoiner sj = new StringJoiner(", ");

        for (Utente proprietario : proprietari) {
            sj.add(proprietario.nome() + ' ' + proprietario.cognome());
        }

        return sj.toString();
    }
}
