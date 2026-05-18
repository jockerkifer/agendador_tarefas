package com.policiapenal.agendador_tarefas.infrastructure.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import com.policiapenal.agendador_tarefas.Business.DTO.UsuarioDTO;
import com.policiapenal.agendador_tarefas.infrastructure.client.UsuarioClient;

@Service
public class UserDetailsServiceImpl{
	
	
	@Autowired
	private UsuarioClient client;

       
    public UserDetails carregaDadosUsuario(String email,String token) {
    	
    	UsuarioDTO usuarioDTO = client.listarUsuarioEmail(email, token);
    	return User
                .withUsername(usuarioDTO.getEmail()) // Define o nome de usuário como o e-mail
                .password(usuarioDTO.getSenha()) // Define a senha do usuário
                .build(); // Constrói o objeto UserDetails
    			
    			
    }
}
