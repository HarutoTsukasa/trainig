package com.senasoft.ecommerce.service;

import java.util.List;
import java.util.Optional;

import com.senasoft.ecommerce.model.Orden;

public interface IOrdenService {

	public Orden save(Orden orden);

	public Optional<Orden> get(Integer id);

	Optional<Orden> findById(Integer id);

	List<Orden> findAll();

	public String generarNumeroOrden();

}
