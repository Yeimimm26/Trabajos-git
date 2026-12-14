import es.iesguzmanes.Calculadora;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        int resultado = Calculadora.sumar(2, 3);
        logger.info("Resultado de sumar(2, 3): " + resultado);
        logger.error("Algo ha fallado a posta");
    }
}