package br.com.api.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositorio  extends  JpaRepository<UserModelo, Long>{
    
    UserModelo findByUsuario (String usuario);
}
