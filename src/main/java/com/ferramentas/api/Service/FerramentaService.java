package com.ferramentas.api.Service;

import com.ferramentas.api.DTO.FerramentaDTO;
import com.ferramentas.api.entity.Ferramenta;
import com.ferramentas.api.Enums.TipoFerramenta;
import com.ferramentas.api.Exception.ResourceNotFoundException;
import com.ferramentas.api.repository.FerramentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FerramentaService {

    @Autowired
    private FerramentaRepository repository;

    // Converter Entity -> DTO
    private FerramentaDTO toDTO(Ferramenta f) {
        FerramentaDTO dto = new FerramentaDTO();
        dto.setId(f.getId());
        dto.setNome(f.getNome());
        dto.setDescricao(f.getDescricao());
        dto.setTipo(f.getTipo() != null ? f.getTipo().name() : null);
        return dto;
    }

    // Converter DTO -> Entity
    private Ferramenta toEntity(FerramentaDTO dto) {
        Ferramenta f = new Ferramenta();
        f.setId(dto.getId());
        f.setNome(dto.getNome());
        f.setDescricao(dto.getDescricao());
        if(dto.getTipo() != null){
            f.setTipo(TipoFerramenta.valueOf(dto.getTipo()));
        }
        return f;
    }

    public List<FerramentaDTO> listar() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public FerramentaDTO buscarPorId(Long id) {
        Ferramenta f = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ferramenta não encontrada com id: " + id));
        return toDTO(f);
    }

    public FerramentaDTO salvar(FerramentaDTO dto) {
        Ferramenta f = toEntity(dto);
        return toDTO(repository.save(f));
    }

    public FerramentaDTO atualizar(Long id, FerramentaDTO dto) {
        Ferramenta f = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ferramenta não encontrada com id: " + id));

        f.setNome(dto.getNome());
        f.setDescricao(dto.getDescricao());
        if(dto.getTipo() != null){
            f.setTipo(TipoFerramenta.valueOf(dto.getTipo()));
        }

        return toDTO(repository.save(f));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Ferramenta não encontrada com id: " + id);
        }
        repository.deleteById(id);
    }
}