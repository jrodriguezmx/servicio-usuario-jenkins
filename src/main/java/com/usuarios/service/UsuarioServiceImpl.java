package com.usuarios.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.usuarios.modelo.Usuarios;
import com.usuarios.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService{
	
	private final UsuarioRepository usuarioRepository;
	
	@Override
	public List<Usuarios> listarUsuarios(){
		return usuarioRepository.findAll();
	}
	
	

}
