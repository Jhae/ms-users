package org.arones.controller;


import org.arones.contract.ms.users.model.UsuarioRequestDto;
import org.arones.contract.ms.users.model.UsuarioResponseDto;
import org.arones.contract.ms.users.resources.UsuariosResource;
import org.arones.service.UsuariosService;
import org.jboss.resteasy.reactive.RestResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UsuariosResourceImplTest {

    @InjectMocks
    UsuariosResourceImpl usuariosResource;

    @Mock
    UsuariosService usuariosService;

    @BeforeEach
    void loadData(){

    }

    @Test
    void getAllUsuarios() {
        // Prepacion de data
        UsuarioResponseDto mockusuarioResDto = new UsuarioResponseDto();
        mockusuarioResDto.setId(1L);
        mockusuarioResDto.setNombre("usuario");
        mockusuarioResDto.setUsuario("user");
        mockusuarioResDto.setMail("test@dominio.com");
        mockusuarioResDto.setCreatedAt(OffsetDateTime.now());
        mockusuarioResDto.setUpdatedAt(OffsetDateTime.now());
        mockusuarioResDto.setNotificado(false);

        List<UsuarioResponseDto> listUsuariosMock = List.of(mockusuarioResDto);
        Mockito.when(usuariosService.listUsuarios()).thenReturn(listUsuariosMock);
        // Test
        RestResponse<List<UsuarioResponseDto>> restResponse = usuariosResource.getAllUsuarios();

        // Evalucion
        Assertions.assertNotNull(restResponse);
        Assertions.assertAll("Validacion de response",
                ()-> Assertions.assertEquals(200, restResponse.getStatus()),
                ()-> Assertions.assertNotNull(restResponse.getEntity()),
                ()-> Assertions.assertInstanceOf(List.class, restResponse.getEntity()),
                ()-> Assertions.assertEquals(1, restResponse.getEntity().size()),
                ()-> Assertions.assertInstanceOf(UsuarioResponseDto.class, restResponse.getEntity().getFirst())
        );
        UsuarioResponseDto usuarioResult = restResponse.getEntity().getFirst();
        Assertions.assertAll("Validar item de lista",
                () -> Assertions.assertEquals(mockusuarioResDto.getId(), usuarioResult.getId()),
                () -> Assertions.assertEquals(mockusuarioResDto.getNombre(), usuarioResult.getNombre()),
                () -> Assertions.assertEquals(mockusuarioResDto.getUsuario(), usuarioResult.getUsuario()),
                () -> Assertions.assertEquals(mockusuarioResDto.getMail(), usuarioResult.getMail()),
                () -> Assertions.assertEquals(mockusuarioResDto.getCreatedAt(), usuarioResult.getCreatedAt()),
                () -> Assertions.assertEquals(mockusuarioResDto.getUpdatedAt(), usuarioResult.getUpdatedAt()),
                () -> Assertions.assertEquals(mockusuarioResDto.getNotificado(), usuarioResult.getNotificado())
        );
    }

    @Test
    void createUsusario() {
        // Preparacion data
        UsuarioResponseDto mockUsuarioResDto = new UsuarioResponseDto();
        mockUsuarioResDto.setId(1L);
        mockUsuarioResDto.setNombre("usuario");
        mockUsuarioResDto.setUsuario("user");
        mockUsuarioResDto.setMail("test@dominio.com");
        mockUsuarioResDto.setCreatedAt(OffsetDateTime.now());
        mockUsuarioResDto.setUpdatedAt(OffsetDateTime.now());
        mockUsuarioResDto.setNotificado(false);

        // cuerpo peticion
        UsuarioRequestDto usuarioRequestDto = new UsuarioRequestDto();
        usuarioRequestDto.setNombre("usuario");
        usuarioRequestDto.setUsuario("user");
        usuarioRequestDto.setMail("test@dominio.com");

        Mockito.when(usuariosService.createUsuario(usuarioRequestDto)).thenReturn(Optional.of(mockUsuarioResDto));

        // test
        RestResponse<UsuarioResponseDto> restResponse = usuariosResource.createUsusario(usuarioRequestDto);

        // evaluacion
        Assertions.assertNotNull(restResponse);
        Assertions.assertAll("Validacion de response",
                ()-> Assertions.assertEquals(201, restResponse.getStatus()),
                //()-> Assertions.assertEquals(restResponse.getEntity()size(), 1),
                ()-> Assertions.assertEquals("/usuarios/"+mockUsuarioResDto.getId(), restResponse.getHeaderString("Location")),
                ()-> Assertions.assertNotNull(restResponse.getEntity()),
                ()-> Assertions.assertInstanceOf(UsuarioResponseDto.class, restResponse.getEntity())
        );
        UsuarioResponseDto usuarioResult = restResponse.getEntity();
        Assertions.assertAll("Validar item ",
                () -> Assertions.assertEquals(mockUsuarioResDto.getId(), usuarioResult.getId()),
                () -> Assertions.assertEquals(mockUsuarioResDto.getNombre(),usuarioResult.getNombre()),
                () -> Assertions.assertEquals(mockUsuarioResDto.getUsuario(), usuarioResult.getUsuario()),
                () -> Assertions.assertEquals(mockUsuarioResDto.getMail(), usuarioResult.getMail()),
                () -> Assertions.assertEquals(mockUsuarioResDto.getCreatedAt(), usuarioResult.getCreatedAt()),
                () -> Assertions.assertEquals(mockUsuarioResDto.getUpdatedAt(), usuarioResult.getUpdatedAt()),
                () -> Assertions.assertEquals(mockUsuarioResDto.getNotificado(), usuarioResult.getNotificado())
        );
    }

    @Test
    void createUsusarioOrq() {
        {
            // Preparacion data
            UsuarioResponseDto mockUsuarioResDto = new UsuarioResponseDto();
            mockUsuarioResDto.setId(1L);
            mockUsuarioResDto.setNombre("usuario");
            mockUsuarioResDto.setUsuario("user");
            mockUsuarioResDto.setMail("test@dominio.com");
            mockUsuarioResDto.setCreatedAt(OffsetDateTime.now());
            mockUsuarioResDto.setUpdatedAt(OffsetDateTime.now());
            mockUsuarioResDto.setNotificado(true);

            // cuerpo peticion
            UsuarioRequestDto usuarioRequestDto = new UsuarioRequestDto();
            usuarioRequestDto.setNombre("usuario");
            usuarioRequestDto.setUsuario("user");
            usuarioRequestDto.setMail("test@dominio.com");

            Mockito.when(usuariosService.createUsuarioOrq(usuarioRequestDto)).thenReturn(Optional.of(mockUsuarioResDto));

            // test
            RestResponse<UsuarioResponseDto> restResponse = usuariosResource.createUsusarioOrq(usuarioRequestDto);

            // evaluacion
            Assertions.assertNotNull(restResponse);
            Assertions.assertAll("Validacion de response",
                    ()-> Assertions.assertEquals(201, restResponse.getStatus()),
                    //()-> Assertions.assertEquals(restResponse.getEntity()size(), 1),
                    ()-> Assertions.assertEquals("/usuarios/"+mockUsuarioResDto.getId(), restResponse.getHeaderString("Location")),
                    ()-> Assertions.assertNotNull(restResponse.getEntity()),
                    ()-> Assertions.assertInstanceOf(UsuarioResponseDto.class, restResponse.getEntity())
            );
            UsuarioResponseDto usuarioResult = restResponse.getEntity();
            Assertions.assertAll("Validar item",
                    () -> Assertions.assertEquals(mockUsuarioResDto.getId(), usuarioResult.getId()),
                    () -> Assertions.assertEquals(mockUsuarioResDto.getNombre(),usuarioResult.getNombre()),
                    () -> Assertions.assertEquals(mockUsuarioResDto.getUsuario(), usuarioResult.getUsuario()),
                    () -> Assertions.assertEquals(mockUsuarioResDto.getMail(), usuarioResult.getMail()),
                    () -> Assertions.assertEquals(mockUsuarioResDto.getCreatedAt(), usuarioResult.getCreatedAt()),
                    () -> Assertions.assertEquals(mockUsuarioResDto.getUpdatedAt(), usuarioResult.getUpdatedAt()),
                    () -> Assertions.assertEquals(mockUsuarioResDto.getNotificado(), usuarioResult.getNotificado())
            );
        }
    }
}