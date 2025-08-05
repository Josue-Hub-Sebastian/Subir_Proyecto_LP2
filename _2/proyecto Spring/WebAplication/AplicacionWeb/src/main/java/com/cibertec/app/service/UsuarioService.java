package com.cibertec.app.service;

import com.cibertec.app.entity.Usuario;

public interface UsuarioService {
    Usuario buscarPorUsername(String username);

	void guardar(Usuario nuevo);
}