package org.arones.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import org.arones.contract.ms.users.model.UsuarioRequestDto;
import org.arones.contract.ms.users.model.UsuarioResponseDto;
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



@ExtendWith(MockitoExtension.class)
class UsuariosResourceImplTest {

    @InjectMocks
    UsuariosResourceImpl usuariosResource;

    @Mock
    UsuariosService usuariosService;

    @BeforeEach
    void loadData() {

    }

    @Test
    void getAllUsuarios() {
        // Prepacion de data
        final UsuarioResponseDto mockusuarioResDto = new UsuarioResponseDto();
        mockusuarioResDto.setId(1L);
        mockusuarioResDto.setNombre("usuario");
        mockusuarioResDto.setUsuario("user");
        mockusuarioResDto.setMail("test@dominio.com");
        mockusuarioResDto.setCreatedAt(OffsetDateTime.now());
        mockusuarioResDto.setUpdatedAt(OffsetDateTime.now());
        mockusuarioResDto.setNotificado(false);

        final List<UsuarioResponseDto> listUsuariosMock = List.of(mockusuarioResDto);
        Mockito.when(usuariosService.listUsuarios()).thenReturn(listUsuariosMock);
        // Test
        final RestResponse<List<UsuarioResponseDto>> restResponse =
                usuariosResource.getAllUsuarios();

        // Evalucion
        assertNotNull(restResponse);
        Assertions.assertAll("Validacion de response",
                () -> assertEquals(200, restResponse.getStatus()),
                () -> assertNotNull(restResponse.getEntity()),
                () -> assertInstanceOf(List.class, restResponse.getEntity()),
                () -> assertEquals(1, restResponse.getEntity().size()),
                () -> assertInstanceOf(UsuarioResponseDto.class,
                                                    restResponse.getEntity().getFirst())
        );
        final UsuarioResponseDto usuarioResult = restResponse.getEntity().getFirst();
        Assertions.assertAll("Validar item de lista",
                () -> assertEquals(mockusuarioResDto.getId(), usuarioResult.getId()),
                () -> assertEquals(mockusuarioResDto.getNombre(), usuarioResult.getNombre()),
                () -> assertEquals(mockusuarioResDto.getUsuario(), usuarioResult.getUsuario()),
                () -> assertEquals(mockusuarioResDto.getMail(), usuarioResult.getMail()),
                () -> assertEquals(mockusuarioResDto.getCreatedAt(), usuarioResult.getCreatedAt()),
                () -> assertEquals(mockusuarioResDto.getUpdatedAt(), usuarioResult.getUpdatedAt()),
                () -> assertEquals(mockusuarioResDto.getNotificado(), usuarioResult.getNotificado())
        );
    }

    @Test
    void createUsusario() {
        // Preparacion data
        final UsuarioResponseDto mockUsuarioResDto = new UsuarioResponseDto();
        mockUsuarioResDto.setId(1L);
        mockUsuarioResDto.setNombre("usuario");
        mockUsuarioResDto.setUsuario("user");
        mockUsuarioResDto.setMail("test@dominio.com");
        mockUsuarioResDto.setCreatedAt(OffsetDateTime.now());
        mockUsuarioResDto.setUpdatedAt(OffsetDateTime.now());
        mockUsuarioResDto.setNotificado(false);

        // cuerpo peticion
        final UsuarioRequestDto usuarioRequestDto = new UsuarioRequestDto();
        usuarioRequestDto.setNombre("usuario");
        usuarioRequestDto.setUsuario("user");
        usuarioRequestDto.setMail("test@dominio.com");

        Mockito.when(usuariosService.createUsuario(usuarioRequestDto))
                .thenReturn(Optional.of(mockUsuarioResDto));

        // test
        final RestResponse<UsuarioResponseDto> restResponse =
                usuariosResource.createUsusario(usuarioRequestDto);

        // evaluacion
        assertNotNull(restResponse);
        Assertions.assertAll("Validacion de response",
                () -> assertEquals(201, restResponse.getStatus()),
                //()-> Assertions.assertEquals(restResponse.getEntity()size(), 1),
                () -> assertEquals("/usuarios/" + mockUsuarioResDto.getId(),
                                            restResponse.getHeaderString("Location")),
                () -> assertNotNull(restResponse.getEntity()),
                () -> assertInstanceOf(UsuarioResponseDto.class, restResponse.getEntity())
        );
        final UsuarioResponseDto usuarioResult = restResponse.getEntity();
        Assertions.assertAll("Validar item ",
                () -> assertEquals(mockUsuarioResDto.getId(), usuarioResult.getId()),
                () -> assertEquals(mockUsuarioResDto.getNombre(), usuarioResult.getNombre()),
                () -> assertEquals(mockUsuarioResDto.getUsuario(), usuarioResult.getUsuario()),
                () -> assertEquals(mockUsuarioResDto.getMail(), usuarioResult.getMail()),
                () -> assertEquals(mockUsuarioResDto.getCreatedAt(), usuarioResult.getCreatedAt()),
                () -> assertEquals(mockUsuarioResDto.getUpdatedAt(), usuarioResult.getUpdatedAt()),
                () -> assertEquals(mockUsuarioResDto.getNotificado(), usuarioResult.getNotificado())
        );
    }

    @Test
    void createUsusarioOrq() {
        {
            // Preparacion data
            final UsuarioResponseDto mockUsuarioResDto = new UsuarioResponseDto();
            mockUsuarioResDto.setId(1L);
            mockUsuarioResDto.setNombre("usuario");
            mockUsuarioResDto.setUsuario("user");
            mockUsuarioResDto.setMail("test@dominio.com");
            mockUsuarioResDto.setCreatedAt(OffsetDateTime.now());
            mockUsuarioResDto.setUpdatedAt(OffsetDateTime.now());
            mockUsuarioResDto.setNotificado(true);

            // cuerpo peticion
            final UsuarioRequestDto usuarioRequestDto = new UsuarioRequestDto();
            usuarioRequestDto.setNombre("usuario");
            usuarioRequestDto.setUsuario("user");
            usuarioRequestDto.setMail("test@dominio.com");

            Mockito.when(usuariosService.createUsuarioOrq(usuarioRequestDto))
                    .thenReturn(Optional.of(mockUsuarioResDto));

            // test
            final RestResponse<UsuarioResponseDto> restResponse =
                    usuariosResource.createUsusarioOrq(usuarioRequestDto);

            // evaluacion
            assertNotNull(restResponse);
            Assertions.assertAll("Validacion de response",
                    () -> assertEquals(201, restResponse.getStatus()),
                    //()-> Assertions.assertEquals(restResponse.getEntity()size(), 1),
                    () -> assertEquals("/usuarios/" + mockUsuarioResDto.getId(),
                                                restResponse.getHeaderString("Location")),
                    () -> assertNotNull(restResponse.getEntity()),
                    () -> assertInstanceOf(UsuarioResponseDto.class, restResponse.getEntity())
            );
            final UsuarioResponseDto usuarioResult = restResponse.getEntity();
            Assertions.assertAll("Validar item",
                    () -> assertEquals(mockUsuarioResDto.getId(), usuarioResult.getId()),
                    () -> assertEquals(mockUsuarioResDto.getNombre(), usuarioResult.getNombre()),
                    () -> assertEquals(mockUsuarioResDto.getUsuario(), usuarioResult.getUsuario()),
                    () -> assertEquals(mockUsuarioResDto.getMail(), usuarioResult.getMail()),
                    () -> assertEquals(mockUsuarioResDto.getCreatedAt(),
                                            usuarioResult.getCreatedAt()),
                    () -> assertEquals(mockUsuarioResDto.getUpdatedAt(),
                                            usuarioResult.getUpdatedAt()),
                    () -> assertEquals(mockUsuarioResDto.getNotificado(),
                                            usuarioResult.getNotificado())
            );
        }
    }
}