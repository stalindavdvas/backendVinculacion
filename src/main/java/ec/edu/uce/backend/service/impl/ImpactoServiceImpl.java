package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ImpactoDTO;
import ec.edu.uce.backend.entity.Impacto;
import ec.edu.uce.backend.repository.ImpactoRepository;
import ec.edu.uce.backend.service.ImpactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ImpactoServiceImpl implements ImpactoService {

    @Autowired
    private ImpactoRepository impactoRepository;

    @Override
    public List<ImpactoDTO> getAllImpactos() {
        return impactoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ImpactoDTO getImpactoById(Long id) {
        return impactoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ImpactoDTO> getImpactosByTipo(Integer tipo) {
        return impactoRepository.findByTipo(tipo).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ImpactoDTO> getImpactosByDescripcion(String descripcion) {
        return impactoRepository.findByDescripcionContaining(descripcion).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ImpactoDTO createImpacto(ImpactoDTO impactoDTO) {
        Impacto impacto = convertToEntity(impactoDTO);
        Impacto saved = impactoRepository.save(impacto);
        return convertToDto(saved);
    }

    @Override
    public ImpactoDTO updateImpacto(Long id, ImpactoDTO impactoDTO) {
        Impacto impacto = impactoRepository.findById(id).orElse(null);
        if (impacto != null) {
            impacto.setDescripcion(impactoDTO.getDescripcion());
            impacto.setTipo(impactoDTO.getTipo());

            Impacto updated = impactoRepository.save(impacto);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteImpacto(Long id) {
        impactoRepository.deleteById(id);
    }

    private ImpactoDTO convertToDto(Impacto impacto) {
        return ImpactoDTO.builder()
                .id(impacto.getId())
                .descripcion(impacto.getDescripcion())
                .tipo(impacto.getTipo())
                .build();
    }

    private Impacto convertToEntity(ImpactoDTO dto) {
        return Impacto.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .tipo(dto.getTipo())
                .build();
    }
}