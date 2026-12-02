import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Reporter {

    public static String costruisciReport(ContoCorrente contoCorrente, List<Movimento> movimenti, long saldo) {
        StringBuilder sb = new StringBuilder();
        sb.append("Conto: ").append(contoCorrente.nome()).append(System.lineSeparator());
        sb.append("Correntisti: ").append(contoCorrente.nomiCorrentisti()).append(System.lineSeparator());
        sb.append("Saldo corrente: ").append(saldo).append(System.lineSeparator());
        sb.append("Numero movimenti: ").append(movimenti.size()).append(System.lineSeparator());

        for (int i = 0; i < movimenti.size(); i++) {
            // Formato: 1. movimento
            sb.append(i + 1).append(". ").append(movimenti.get(i)).append(System.lineSeparator());
        }

        return sb.toString();
    }


    public static void salvaSuFile(Path file, String contenuto) {
        try {
            Files.writeString(file, contenuto, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Impossibile salvare i movimenti in " + file, e);
        }

        System.out.println("Storico salvato in " + file.toAbsolutePath());
    }
}
