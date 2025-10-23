package ve.com.telefonica.filiationdata_springboot_client.runner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ve.com.telefonica.filiationdata.runner.FiliationData;


@Component
public class SmsConsumerRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
        System.out.println("=== Iniciando consumidor de SMS ===");

        String addrAut = "04146678609";
        String addrSol = "04140000005";
        Integer idInbox = 1;


        try {
            FiliationData.consultFiliationData(addrAut, addrSol, idInbox);
            System.out.println("=== Proceso finalizado correctamente ===");
        } catch (Exception e) {
            System.err.println("Error ejecutando el consumidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}




