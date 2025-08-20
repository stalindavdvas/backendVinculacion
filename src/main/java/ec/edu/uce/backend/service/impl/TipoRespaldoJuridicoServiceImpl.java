package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.TipoRespaldoJuridicoDTO;
import ec.edu.uce.backend.entity.TipoRespaldoJuridico;
import ec.edu.uce.backend.repository.TipoRespaldoJuridicoRepository;
import ec.edu.uce.backend.service.TipoRespaldoJuridicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TipoRespaldoJuridicoServiceImpl implements TipoRespaldoJuridicoService {

    @Autowired
    private TipoRespaldoJuridicoRepository tipoRespaldoJuridicoRepository;

    @Override
    public List<TipoRespaldoJuridicoDTO> getAllTiposRespaldo() {
        return tipoRespaldoJuridicoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public TipoRespaldoJuridicoDTO getTipoRespaldoById(Long id) {
        return tipoRespaldoJuridicoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public TipoRespaldoJuridicoDTO createTipoRespaldo(TipoRespaldoJuridicoDTO tipoRespaldoDTO) {
        TipoRespaldoJuridico tipoRespaldo = convertToEntity(tipoRespaldoDTO);
        TipoRespaldoJuridico saved = tipoRespaldoJuridicoRepository.save(tipoRespaldo);
        return convertToDto(saved);
    }

    @Override
    public TipoRespaldoJuridicoDTO updateTipoRespaldo(Long id, TipoRespaldoJuridicoDTO tipoRespaldoDTO) {
        TipoRespaldoJuridico tipoRespaldo = tipoRespaldoJuridicoRepository.findById(id).orElse(null);
        if (tipoRespaldo != null) {
            tipoRespaldo.setDescripcion(tipoRespaldoDTO.getDescripcion());
            TipoRespaldoJuridico updated = tipoRespaldoJuridicoRepository.save(tipoRespaldo);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteTipoRespaldo(Long id) {
        tipoRespaldoJuridicoRepository.deleteById(id);
    }

    private TipoRespaldoJuridicoDTO convertToDto(TipoRespaldoJuridico tipoRespaldo) {
        return TipoRespaldoJuridicoDTO.builder()
                .id(tipoRespaldo.getId())
                .descripcion(tipoRespaldo.getDescripcion())
                .build();
    }

    private TipoRespaldoJuridico convertToEntity(TipoRespaldoJuridicoDTO dto) {
        return TipoRespaldoJuridico.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .build();
    }
}