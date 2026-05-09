
import jakarta.enterprise.context.ApplicationScoped;
import java.edu.ec.pa2.Eventos.Auditar;

@ApplicationScoped
@Priority()
public class AuditoriaMail implements Auditar {

    public void imprimir(String mensaje) {
        System.out.println("Se realiza auditoria poir Mail");
    }

}
