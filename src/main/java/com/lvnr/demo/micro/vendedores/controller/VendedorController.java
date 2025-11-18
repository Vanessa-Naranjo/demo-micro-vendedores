package com.lvnr.demo.micro.vendedores.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lvnr.demo.micro.vendedores.dto.VendedorDto;
import com.lvnr.demo.micro.vendedores.service.VendedorService;

@RestController
public class VendedorController {

	@Autowired
	private VendedorService vendedorService;

	@PostMapping
	public ResponseEntity<VendedorDto> crearVendedor(@RequestBody VendedorDto vendedorDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(vendedorService.crearVendedor(vendedorDto));
	}

	@GetMapping
	public ResponseEntity<List<VendedorDto>> consultarVendedores() {
		return ResponseEntity.ok(vendedorService.consultarVendedores());
	}

	@GetMapping("/consultarVendedorPorCodigo/{codigoVendedor}")
	public ResponseEntity<VendedorDto> consultarPorCodigo(@PathVariable Integer codigoVendedor) {
		return ResponseEntity.ok(vendedorService.consultarPorCodigo(codigoVendedor));
	}

	@PutMapping("/{id}")
	public ResponseEntity<VendedorDto> actualizarVendedor(@RequestBody VendedorDto vendedorDto,
			@PathVariable Integer id) {
		return ResponseEntity.status(HttpStatus.CREATED).body(vendedorService.actualizarVendedor(vendedorDto, id));

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> eliminarVendedor(@PathVariable Integer id) {
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(vendedorService.eliminarVendedor(id));
	}
}
