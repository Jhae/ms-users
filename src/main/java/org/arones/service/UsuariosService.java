package org.arones.service;

import java.util.List;
import java.util.Optional;

import org.arones.contract.ms.users.model.UsuarioRequestDto;
import org.arones.contract.ms.users.model.UsuarioResponseDto;

public interface UsuariosService {

    List<UsuarioResponseDto> listUsuarios();
    Optional<UsuarioResponseDto> createUsuario(UsuarioRequestDto usuarioRequestDto);
    Optional<UsuarioResponseDto> createUsuarioOrq(UsuarioRequestDto usuarioRequestDto);
    Optional<UsuarioResponseDto> actualizarUsuario();
    void eliminarUsuario();

    void actualizarUsuarioNotificado(Long id);
}
