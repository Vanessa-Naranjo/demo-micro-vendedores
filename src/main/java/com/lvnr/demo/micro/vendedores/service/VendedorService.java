package com.lvnr.demo.micro.vendedores.service;

import java.util.List;

import com.lvnr.demo.micro.vendedores.dto.VendedorDto;

public interface VendedorService {

	public VendedorDto crearVendedor(VendedorDto vendedorDto);

	public List<VendedorDto> consultarVendedores();

	public VendedorDto consultarPorCodigo(Integer codigoVendedor);

	public VendedorDto actualizarVendedor(VendedorDto vendedorDto, Integer codigoVendedor);

	public String eliminarVendedor(Integer codigoVendedor);

}
