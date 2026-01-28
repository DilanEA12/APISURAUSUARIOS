package com.example.APISURAUSUARIOS.repositorios;

import com.example.APISURAUSUARIOS.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRepositorioUsuario extends JpaRepository<Usuario,Integer> {



}
