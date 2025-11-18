package com.lvnr.demo.micro.vendedores.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lvnr.demo.micro.vendedores.dto.VendedorDto;
import com.lvnr.demo.micro.vendedores.entity.VendedorEntity;
import com.lvnr.demo.micro.vendedores.repository.VendedorRepository;
import com.lvnr.demo.micro.vendedores.service.VendedorService;

@Service
public class VendedorServiceImpl implements VendedorService {

	@Autowired
	private VendedorRepository vendedorRepository;

	@Override
	public VendedorDto crearVendedor(VendedorDto vendedorDto) {
		VendedorEntity vendedorEntity = new VendedorEntity();
		vendedorEntity.setNombres(vendedorDto.getNombres());
		vendedorEntity.setPrimerApellido(vendedorDto.getPrimerApellido());
		vendedorEntity.setSegundoApellido(vendedorDto.getSegundoApellido());
		vendedorEntity.setCodigoVendedor(vendedorDto.getCodigoVendedor());
		vendedorRepository.save(vendedorEntity);
		vendedorDto.setId(vendedorEntity.getId());

		return vendedorDto;
	}

	@Override
	public List<VendedorDto> consultarVendedores() {
		List<VendedorDto> vendedoresDto = new ArrayList<>();
		List<VendedorEntity> vendedoresEntity = vendedorRepository.findAll();

		for (VendedorEntity vendedorEntity : vendedoresEntity) {
			VendedorDto vendedorDto = new VendedorDto();
			vendedorDto.setId(vendedorEntity.getId());
			vendedorDto.setNombres(vendedorEntity.getNombres());
			vendedorDto.setPrimerApellido(vendedorEntity.getPrimerApellido());
			vendedorDto.setSegundoApellido(vendedorEntity.getSegundoApellido());
			vendedorDto.setCodigoVendedor(vendedorEntity.getCodigoVendedor());

			vendedoresDto.add(vendedorDto);

		}

		return vendedoresDto;
	}

	@Override
	public VendedorDto consultarPorCodigo(Integer codigoVendedor) {
		VendedorEntity vendedorEntity = this.vendedorRepository.findBycodigoVendedor(codigoVendedor);
		VendedorDto vendedorDto = new VendedorDto();
		vendedorDto.setId(vendedorEntity.getId());
		vendedorDto.setNombres(vendedorEntity.getNombres());
		vendedorDto.setPrimerApellido(vendedorEntity.getPrimerApellido());
		vendedorDto.setSegundoApellido(vendedorEntity.getSegundoApellido());
		vendedorDto.setCodigoVendedor(vendedorEntity.getCodigoVendedor());

		return vendedorDto;
	}

	@Override
	public VendedorDto actualizarVendedor(VendedorDto vendedorDto, Integer id) {
		VendedorEntity vendedorEntity = this.vendedorRepository.findById(id).get();
		vendedorEntity.setNombres(vendedorDto.getNombres());
		vendedorEntity.setPrimerApellido(vendedorDto.getPrimerApellido());
		vendedorEntity.setSegundoApellido(vendedorDto.getSegundoApellido());
		vendedorEntity.setCodigoVendedor(vendedorDto.getCodigoVendedor());
		vendedorRepository.save(vendedorEntity);
		vendedorDto.setId(vendedorEntity.getId());
		
		return vendedorDto;
	}

	@Override
	public String eliminarVendedor(Integer id) {
		if(this.vendedorRepository.existsById(id)) {
			this.vendedorRepository.deleteById(id);
			return "El vendedor se ha eliminado:" +id;
		}
		return "El vendedor no existe:" +id;
	}

}
