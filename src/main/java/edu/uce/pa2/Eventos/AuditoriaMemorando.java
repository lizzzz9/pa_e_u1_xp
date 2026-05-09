
import jakarta.enterprice.context.ApplicationScoped;

@ApplicationScoped
public class AuditoriaMemorando implements Auditar {

    public void imprimir(String mensaje) {
        System.out.println("Se realiza auditoria por Memorando");

    }

}
