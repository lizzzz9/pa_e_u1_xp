
@QuarkusMain

public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);

    }
    @Inject
    public ProcesadorEventosService eventosService;

    public static class App extends QuarkusApplication {

        Usuario us1 = new Usuario("Ximena Pulupa", "1725549297");

    }

}
