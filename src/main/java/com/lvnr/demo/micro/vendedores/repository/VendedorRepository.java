package com.lvnr.demo.micro.vendedores.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lvnr.demo.micro.vendedores.entity.VendedorEntity;

@Repository
public interface VendedorRepository extends JpaRepository<VendedorEntity, Integer> {

	VendedorEntity findBycodigoVendedor(Integer codigoVendedor);
	
	boolean existsBycodigoVendedor(Integer codigoVendedor);
	
	boolean deleteBycodigoVendedor(Integer codigoVendedor);
}
