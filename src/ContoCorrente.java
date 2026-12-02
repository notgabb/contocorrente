import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class ContoCorrente {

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

    public synchronized long saldo() {
        return saldo;
    }

    public synchronized List<Movimento> movimenti() {
        return List.copyOf(movimenti);
    }

    public synchronized void impostaSaldo(long saldo) {
        this.saldo = saldo;
        movimenti.add(new Movimento(saldo, Movimento.Operazione.IMPOSTA));
    }

    public synchronized void deposita(long quantita) {
        saldo += quantita;
        movimenti.add(new Movimento(saldo, Movimento.Operazione.DEPOSITA));
    }

    public synchronized void detrai(long quantita) {
        if (quantita > saldo) {
            throw new IllegalArgumentException("Non hai abbastanza soldi!");
        }

        saldo -= quantita;
        movimenti.add(new Movimento(saldo, Movimento.Operazione.DETRAI));
    }

    public synchronized void stampaMovimenti(Path file) {
        String report = Reporter.costruisciReport(this, movimenti, saldo);

        System.out.println(report);
        Reporter.salvaSuFile(file, report);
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
