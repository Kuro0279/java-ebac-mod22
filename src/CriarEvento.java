import java.time.LocalDateTime;

public class CriarEvento {
    String nome;
    String data;
    String hora;
    String diaDaSemana;

    public CriarEvento(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        dataHora = dataHora.plusDays(5);
        this.data = dataHora.getDayOfMonth() + "/" + dataHora.getMonthValue() + "/" + dataHora.getYear();
        this.hora = dataHora.getHour() + ":" + (dataHora.getMinute() < 10 ? "0" : "") + dataHora.getMinute();
        this.diaDaSemana = diaDaSemana.diaSemana;
    }

    @Override
    public String toString() {
        return "Nome do evento: " + nome +
                ";\nDia do evento: " + data + ", dia da semana: " + diaDaSemana +
                ";\nHora do evento: " + hora;
    }
}
