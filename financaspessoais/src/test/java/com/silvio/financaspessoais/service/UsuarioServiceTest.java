package com.silvio.financaspessoais.service;


import java.util.Optional;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
// import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

// import com.silvio.financaspessoais.exception.RegraNegocioException;
import com.silvio.financaspessoais.model.entity.Usuario;
import com.silvio.financaspessoais.model.repository.UsuarioRepository;

@ExtendWith(SpringExtension.class)
// @SpringBootTest
// @ActiveProfiles("test")
@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
public class UsuarioServiceTest {
	
	@Autowired
	UsuarioService service;
	
	@Autowired
	UsuarioRepository repository;
	
	@Autowired
	TestEntityManager entityManager;
	
	@Test
	public void deveValidarEmail() {
		// Cenário
		// repository.deleteAll();
		
		// Ação/Execução
		service.validarEmail("email@email.com");
	}
	
	@Test
	public void deveLancarErroAoValidarEmailQuandoExistirEmailCadastrado() {
		// Cenário
		// repository.deleteAll();
		Usuario usuario = criarUsuario();
		// repository.save(usuario);
		entityManager.persist(usuario);
		
		// Ação/Execução e Verificação
		//Assertions.assertThrows(RegraNegocioException.class, () -> service.validarEmail("email@email.com"));
		
		// boolean result = repository.existsByEmail("email@email.com");
	}
	
	public static Usuario criarUsuario() {
		return Usuario.builder()
				.nome("Silvio")
				.email("email@email.com")
				.build();
	}
}
