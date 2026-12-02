public record Movimento(long saldo, Operazione operazione) {

    public enum Operazione {
        IMPOSTA,
        DEPOSITA,
        DETRAI
    }
}
