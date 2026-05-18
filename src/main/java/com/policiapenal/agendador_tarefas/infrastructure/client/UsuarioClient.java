package com.policiapenal.agendador_tarefas.infrastructure.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import com.policiapenal.agendador_tarefas.Business.DTO.UsuarioDTO;



@FeignClient(name="usuario",url = "${usuario.url}")
public interface UsuarioClient {
	
	@GetMapping("/usuario")
	UsuarioDTO listarUsuarioEmail(@RequestParam("email") String  email, @RequestHeader("Authorization") String token );
		
	
	

}
