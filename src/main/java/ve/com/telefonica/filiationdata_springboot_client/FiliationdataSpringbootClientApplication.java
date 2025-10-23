package ve.com.telefonica.filiationdata_springboot_client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
		"ve.com.telefonica.filiationdata",              // la librería
		"ve.com.telefonica.filiationdata_springboot_client"  //la app consumidora
})
public class FiliationdataSpringbootClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(FiliationdataSpringbootClientApplication.class, args);
	}

}
