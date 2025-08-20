package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ColectivoSocialDTO;
import ec.edu.uce.backend.entity.ColectivoSocial;
import ec.edu.uce.backend.entity.TipoRespaldoJuridico;
import ec.edu.uce.backend.repository.ColectivoSocialRepository;
import ec.edu.uce.backend.repository.TipoRespaldoJuridicoRepository;
import ec.edu.uce.backend.service.ColectivoSocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ColectivoSocialServiceImpl implements ColectivoSocialService {

    @Autowired
    private ColectivoSocialRepository colectivoSocialRepository;

    @Autowired
    private TipoRespaldoJuridicoRepository tipoRespaldoJuridicoRepository;

    @Override
    public List<ColectivoSocialDTO> getAllColectivos() {
        return colectivoSocialRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ColectivoSocialDTO getColectivoById(Long id) {
        return colectivoSocialRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ColectivoSocialDTO> getColectivosByCreatedBy(Long createdBy) {
        return colectivoSocialRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ColectivoSocialDTO> getColectivosByTipo(Integer tipo) {
        return colectivoSocialRepository.findByTipo(tipo).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ColectivoSocialDTO createColectivo(ColectivoSocialDTO colectivoDTO) {
        ColectivoSocial colectivo = convertToEntity(colectivoDTO);
        ColectivoSocial saved = colectivoSocialRepository.save(colectivo);
        return convertToDto(saved);
    }

    @Override
    public ColectivoSocialDTO updateColectivo(Long id, ColectivoSocialDTO colectivoDTO) {
        ColectivoSocial colectivo = colectivoSocialRepository.findById(id).orElse(null);
        if (colectivo != null) {
            colectivo.setNombre(colectivoDTO.getNombre());
            colectivo.setCreatedBy(colectivoDTO.getCreatedBy());
            colectivo.setTipo(colectivoDTO.getTipo());
            colectivo.setArchivoRespaldoJuridico(colectivoDTO.getArchivoRespaldoJuridico());
            colectivo.setUbicacionId(colectivoDTO.getUbicacionId());
            colectivo.setTelefono(colectivoDTO.getTelefono());
            colectivo.setCelular(colectivoDTO.getCelular());
            colectivo.setEstado(colectivoDTO.getEstado());

            // Actualizar relación con TipoRespaldoJuridico
            if (colectivoDTO.getTipoRespaldoJuridicoId() != null) {
                TipoRespaldoJuridico tipoRespaldo = tipoRespaldoJuridicoRepository.findById(colectivoDTO.getTipoRespaldoJuridicoId()).orElse(null);
                colectivo.setTipoRespaldoJuridico(tipoRespaldo);
            }

            ColectivoSocial updated = colectivoSocialRepository.save(colectivo);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteColectivo(Long id) {
        colectivoSocialRepository.deleteById(id);
    }

    private ColectivoSocialDTO convertToDto(ColectivoSocial colectivo) {
        return ColectivoSocialDTO.builder()
                .id(colectivo.getId())
                .nombre(colectivo.getNombre())
                .createdBy(colectivo.getCreatedBy())
                .tipo(colectivo.getTipo())
                .tipoRespaldoJuridicoId(colectivo.getTipoRespaldoJuridico() != null ? colectivo.getTipoRespaldoJuridico().getId() : null)
                .archivoRespaldoJuridico(colectivo.getArchivoRespaldoJuridico())
                .ubicacionId(colectivo.getUbicacionId())
                .telefono(colectivo.getTelefono())
                .celular(colectivo.getCelular())
                .estado(colectivo.getEstado())
                .build();
    }

    private ColectivoSocial convertToEntity(ColectivoSocialDTO dto) {
        ColectivoSocial colectivo = ColectivoSocial.builder()
                .id(dto.getId())
                .nombre(dto.getNombre())
                .createdBy(dto.getCreatedBy())
                .tipo(dto.getTipo())
                .archivoRespaldoJuridico(dto.getArchivoRespaldoJuridico())
                .ubicacionId(dto.getUbicacionId())
                .telefono(dto.getTelefono())
                .celular(dto.getCelular())
                .estado(dto.getEstado())
                .build();

        // Establecer relación con TipoRespaldoJuridico
        if (dto.getTipoRespaldoJuridicoId() != null) {
            TipoRespaldoJuridico tipoRespaldo = tipoRespaldoJuridicoRepository.findById(dto.getTipoRespaldoJuridicoId()).orElse(null);
            colectivo.setTipoRespaldoJuridico(tipoRespaldo);
        }

        return colectivo;
    }
}