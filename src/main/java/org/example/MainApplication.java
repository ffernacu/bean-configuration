package org.example;

import org.example.model.Empleado;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class MainApplication {

    public static void main(String[] args) {
        // 1. inicializa el contenedor de spring
        // 2. instancia los objetos del bean
        // 3. inyecta el contructor
        ConfigurableApplicationContext context = SpringApplication.run(MainApplication.class);
        // 4. obtiene el bean de empleado listo para su uso
        Empleado result = context.getBean(Empleado.class);
        result.setId("1");
        result.setName("anns");
        System.out.println(result);
        // 5. se apaga el contenedor de spring
        context.close();

    }

}
