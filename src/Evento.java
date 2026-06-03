import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.ZoneId;

public static void main(String[] args) {
    ZoneId fuso = ZoneId.of("America/Sao_Paulo");
    LocalDateTime dataHora = LocalDateTime.now(fuso);
    DayOfWeek inputDiaDaSemana = DayOfWeek.from(LocalDateTime.now(fuso));
    DiaDaSemana diaDaSemana = switch (inputDiaDaSemana) {
        case SUNDAY -> DiaDaSemana.DOMINGO;
        case MONDAY -> DiaDaSemana.SEGUNDA;
        case TUESDAY -> DiaDaSemana.TERCA;
        case WEDNESDAY -> DiaDaSemana.QUARTA;
        case THURSDAY -> DiaDaSemana.QUINTA;
        case FRIDAY -> DiaDaSemana.SEXTA;
        case SATURDAY -> DiaDaSemana.SABADO;
    };
    String nome = "Reunião importante";

    CriarEvento evento1 = new CriarEvento(nome, dataHora, diaDaSemana);

    System.out.println(evento1);
}

