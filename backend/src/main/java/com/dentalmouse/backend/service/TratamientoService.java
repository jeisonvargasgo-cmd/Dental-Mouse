package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.TratamientoRequest;
import com.dentalmouse.backend.dto.TratamientoResponse;
import com.dentalmouse.backend.exception.ConflictoException;
import com.dentalmouse.backend.exception.RecursoNoEncontradoException;
import com.dentalmouse.backend.model.Tratamiento;
import com.dentalmouse.backend.repository.TratamientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TratamientoService {

    private final TratamientoRepository repository;

    public List<TratamientoResponse> listar() {
        return repository.findAll().stream().map(TratamientoResponse::de).toList();
    }

    public TratamientoResponse buscar(Long id) {
        return TratamientoResponse.de(obtener(id));
    }

    public TratamientoResponse crear(TratamientoRequest r) {
        if (repository.existsByNombre(r.nombre())) {
            throw new ConflictoException("Ya existe un tratamiento con ese nombre");
        }
        Tratamiento t = new Tratamiento();
        aplicar(t, r);
        return TratamientoResponse.de(repository.save(t));
    }

    public TratamientoResponse actualizar(Long id, TratamientoRequest r) {
        Tratamiento t = obtener(id);
        if (repository.existsByNombreAndIdNot(r.nombre(), id)) {
            throw new ConflictoException("Ya existe otro tratamiento con ese nombre");
        }
        aplicar(t, r);
        return TratamientoResponse.de(repository.save(t));
    }

    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    private void aplicar(Tratamiento t, TratamientoRequest r) {
        t.setNombre(r.nombre());
        t.setDuracionMin(r.duracionMin());
        t.setDescripcion(r.descripcion());
    }

    private Tratamiento obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Tratamiento no encontrado con id " + id));
    }
}