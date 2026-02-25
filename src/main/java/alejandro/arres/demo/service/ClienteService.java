package alejandro.arres.demo.service;

import alejandro.arres.demo.dto.cliente.ClienteCreateDto;
import alejandro.arres.demo.dto.cliente.ClienteResponseDto;
import alejandro.arres.demo.entity.Cliente;
import alejandro.arres.demo.exception.BadRequestException;
import alejandro.arres.demo.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepo;

    public ClienteResponseDto registrar(ClienteCreateDto dto) {
        if (clienteRepo.existsByEmail(dto.email())) {
            throw new BadRequestException("Ya existe un cliente con ese email");
        }

        Cliente c = Cliente.builder()
                .nombre(dto.nombre())
                .email(dto.email())
                .telefono(dto.telefono())
                .build();

        c = clienteRepo.save(c);

        return new ClienteResponseDto(c.getId(), c.getNombre(), c.getEmail(), c.getTelefono());
    }
}
