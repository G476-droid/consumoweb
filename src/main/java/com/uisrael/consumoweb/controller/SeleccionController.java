package com.uisrael.consumoweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/seleccion")
public class SeleccionController {
	
	@GetMapping
	public String leerPagina() {
		return "/selecciones/listarseleccion";
	}

}
