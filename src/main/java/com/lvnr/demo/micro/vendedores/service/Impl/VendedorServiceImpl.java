package com.lvnr.demo.micro.vendedores.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
		if (!vendedorRepository.existsBycodigoVendedor(vendedorDto.getCodigoVendedor())) {
			vendedorRepository.save(vendedorEntity);
		} else {
			throw new IllegalArgumentException("El vendedor ya existe: " + vendedorDto.getCodigoVendedor());
		}

		return vendedorDto;
	}

	@Override
	public List<VendedorDto> consultarVendedores() {
		List<VendedorDto> vendedoresDto = new ArrayList<>();
		List<VendedorEntity> vendedoresEntity = vendedorRepository.findAll();

		for (VendedorEntity vendedorEntity : vendedoresEntity) {
			VendedorDto vendedorDto = new VendedorDto();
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
		vendedorDto.setNombres(vendedorEntity.getNombres());
		vendedorDto.setPrimerApellido(vendedorEntity.getPrimerApellido());
		vendedorDto.setSegundoApellido(vendedorEntity.getSegundoApellido());
		vendedorDto.setCodigoVendedor(vendedorEntity.getCodigoVendedor());

		return vendedorDto;
	}

	@Override
	public VendedorDto actualizarVendedor(VendedorDto vendedorDto, Integer codigoVendedor) {
		VendedorEntity vendedorEntity = this.vendedorRepository.findBycodigoVendedor(codigoVendedor);
		vendedorEntity.setNombres(vendedorDto.getNombres());
		vendedorEntity.setPrimerApellido(vendedorDto.getPrimerApellido());
		vendedorEntity.setSegundoApellido(vendedorDto.getSegundoApellido());
		vendedorEntity.setCodigoVendedor(vendedorDto.getCodigoVendedor());
		if (codigoVendedor != vendedorDto.getCodigoVendedor()) {
			if (this.vendedorRepository.existsBycodigoVendedor(vendedorDto.getCodigoVendedor())) {
				throw new IllegalArgumentException(
						"El codigo del vendedor ya existe: " + vendedorDto.getCodigoVendedor());
			}
		}
		vendedorRepository.save(vendedorEntity);

		return vendedorDto;
	}

	@Override
	@Transactional
	public String eliminarVendedor(Integer codigoVendedor) {
		if (this.vendedorRepository.existsBycodigoVendedor(codigoVendedor)) {
			this.vendedorRepository.deleteBycodigoVendedor(codigoVendedor);
			return "El vendedor se ha eliminado:" + codigoVendedor;
		}
		return "El vendedor no existe:" + codigoVendedor;
	}

}
