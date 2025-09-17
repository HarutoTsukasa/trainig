package com.senasoft.ecommerce.service;

import java.util.List;
import java.util.Optional;

import com.senasoft.ecommerce.model.Usuario;

public interface IUsuarioService {

	// metodos crud

	public Usuario save(Usuario usuario);

	public Optional<Usuario> get(Integer id);

	public void update(Usuario usuario);

	public void delete(Integer id);

	Optional<Usuario> findByEmail(String email);

	Optional<Usuario> findById(Integer id);

	List<Usuario> findAll();

}
