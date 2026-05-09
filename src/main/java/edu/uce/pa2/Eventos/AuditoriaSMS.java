import  jakarta.enterprice.context.ApplicationScoped;


@ApplicationScoped  
public class AuditoriaSMS implemets Auditar{
    public void imprimir(String mensaje){
        System.out.println("Se esta realizando auditoria por SMS");
    }


}
