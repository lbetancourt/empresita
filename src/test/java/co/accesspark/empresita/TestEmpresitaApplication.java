package co.accesspark.empresita;

import org.springframework.boot.SpringApplication;

public class TestEmpresitaApplication {

	public static void main(String[] args) {
		SpringApplication.from(Application::main).with(TestcontainersConfiguration.class).run(args);
	}

}
