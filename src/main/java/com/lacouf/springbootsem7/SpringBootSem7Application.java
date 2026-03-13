package com.lacouf.springbootsem7;

import com.lacouf.springbootsem7.modele.Cours;
import com.lacouf.springbootsem7.modele.Prof;
import com.lacouf.springbootsem7.service.DemoService;
import com.lacouf.springbootsem7.utils.TcpServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;

import javax.sql.DataSource;
import java.time.LocalDate;

@SpringBootApplication
public class SpringBootSem7Application implements CommandLineRunner {

    private DemoService demoService;

    private DataSourceProperties dataSourceProperties;

    public SpringBootSem7Application(DemoService demoService, DataSourceProperties dataSourceProperties) {
        this.demoService = demoService;
        this.dataSourceProperties = dataSourceProperties;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringBootSem7Application.class, args);
    }


    // Presentation
    @Override
    public void run(String... args) throws Exception {
        String dbUrl = dataSourceProperties.getUrl();
        int lastIndex = dbUrl.lastIndexOf(':');
        dbUrl = dbUrl.substring(lastIndex + 1);
        TcpServer.createTcpServer(dbUrl);
        System.out.println("Execute quand Spring est parti");

        final Prof prof = demoService.saveProf("Zak", "Zak", "zak@zak.com",
                25, LocalDate.of(1984, 12, 12), true);

        demoService.saveCours(new Cours("Math", prof, 10, 5));

        IO.println(demoService.findAllProfs());


        System.out.println(prof);
    }
}
