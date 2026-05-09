
import sun.jvm.hotspot.oops.Instance;
import jakarta.inject.Inject;

public class ProcesadorEventosService {

    @Inject
    private Instance<Auditar> auditar;

    public void registrar(Usuario usuario, Evento tipoEvento ){

        for (Auditar a: auditar){
            System.out.println();

            
        }





    }

}
