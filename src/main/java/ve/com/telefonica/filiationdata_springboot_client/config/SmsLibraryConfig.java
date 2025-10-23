package ve.com.telefonica.filiationdata_springboot_client.config;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = {
        "ve.com.telefonica.filiationdata.service",
        "ve.com.telefonica.filiationdata.util",
        "ve.com.telefonica.filiationdata.dto",
        "ve.com.telefonica.filiationdata.repository",
        "ve.com.telefonica.filiationdata.config",
        "ve.com.telefonica.filiationdata.exception",
        "ve.com.telefonica.filiationdata.runner",
        "ve.com.telefonica.filiationdata.entity",
        "ve.com.telefonica.filiationdata.abstraction"
})
public class SmsLibraryConfig {

}