package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ConvenioDTO;
import ec.edu.uce.backend.entity.Convenio;
import ec.edu.uce.backend.repository.ConvenioRepository;
import ec.edu.uce.backend.service.ConvenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConvenioServiceImpl implements ConvenioService {

    @Autowired
    private ConvenioRepository convenioRepository;

    @Override
    public List<ConvenioDTO> getAllConvenios() {
        return convenioRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ConvenioDTO getConvenioById(Long id) {
        return convenioRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ConvenioDTO> getConveniosByCreatedBy(Long createdBy) {
        return convenioRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ConvenioDTO> getConveniosByEstado(Integer estado) {
        return convenioRepository.findByEstado(estado).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ConvenioDTO> getConveniosByTipo(Integer tipo) {
        return convenioRepository.findByTipo(tipo).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ConvenioDTO createConvenio(ConvenioDTO convenioDTO) {
        Convenio convenio = convertToEntity(convenioDTO);
        Convenio saved = convenioRepository.save(convenio);
        return convertToDto(saved);
    }

    @Override
    public ConvenioDTO updateConvenio(Long id, ConvenioDTO convenioDTO) {
        Convenio convenio = convenioRepository.findById(id).orElse(null);
        if (convenio != null) {
            convenio.setCreatedBy(convenioDTO.getCreatedBy());
            convenio.setAdministradorColectivoId(convenioDTO.getAdministradorColectivoId());
            convenio.setRepresentanteColectivoId(convenioDTO.getRepresentanteColectivoId());
            convenio.setAdministradorConvenioId(convenioDTO.getAdministradorConvenioId());
            convenio.setRepresentanteConvenioId(convenioDTO.getRepresentanteConvenioId());
            convenio.setTipo(convenioDTO.getTipo());
            convenio.setLineaOperativa(convenioDTO.getLineaOperativa());
            convenio.setEstado(convenioDTO.getEstado());
            convenio.setRegistrante(convenioDTO.getRegistrante());
            convenio.setNombre(convenioDTO.getNombre());
            convenio.setObjeto(convenioDTO.getObjeto());
            convenio.setFechaInicio(convenioDTO.getFechaInicio());
            convenio.setFechaFin(convenioDTO.getFechaFin());
            convenio.setFechaFirma(convenioDTO.getFechaFirma());
            convenio.setNumero(convenioDTO.getNumero());
            convenio.setAlcanceTerritorial(convenioDTO.getAlcanceTerritorial());
            convenio.setArchivoConvenio(convenioDTO.getArchivoConvenio());

            Convenio updated = convenioRepository.save(convenio);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteConvenio(Long id) {
        convenioRepository.deleteById(id);
    }

    private ConvenioDTO convertToDto(Convenio convenio) {
        return ConvenioDTO.builder()
                .id(convenio.getId())
                .createdBy(convenio.getCreatedBy())
                .administradorColectivoId(convenio.getAdministradorColectivoId())
                .representanteColectivoId(convenio.getRepresentanteColectivoId())
                .administradorConvenioId(convenio.getAdministradorConvenioId())
                .representanteConvenioId(convenio.getRepresentanteConvenioId())
                .tipo(convenio.getTipo())
                .lineaOperativa(convenio.getLineaOperativa())
                .estado(convenio.getEstado())
                .registrante(convenio.getRegistrante())
                .nombre(convenio.getNombre())
                .objeto(convenio.getObjeto())
                .fechaInicio(convenio.getFechaInicio())
                .fechaFin(convenio.getFechaFin())
                .fechaFirma(convenio.getFechaFirma())
                .numero(convenio.getNumero())
                .alcanceTerritorial(convenio.getAlcanceTerritorial())
                .archivoConvenio(convenio.getArchivoConvenio())
                .build();
    }

    private Convenio convertToEntity(ConvenioDTO dto) {
        return Convenio.builder()
                .id(dto.getId())
                .createdBy(dto.getCreatedBy())
                .administradorColectivoId(dto.getAdministradorColectivoId())
                .representanteColectivoId(dto.getRepresentanteColectivoId())
                .administradorConvenioId(dto.getAdministradorConvenioId())
                .representanteConvenioId(dto.getRepresentanteConvenioId())
                .tipo(dto.getTipo())
                .lineaOperativa(dto.getLineaOperativa())
                .estado(dto.getEstado())
                .registrante(dto.getRegistrante())
                .nombre(dto.getNombre())
                .objeto(dto.getObjeto())
                .fechaInicio(dto.getFechaInicio())
                .fechaFin(dto.getFechaFin())
                .fechaFirma(dto.getFechaFirma())
                .numero(dto.getNumero())
                .alcanceTerritorial(dto.getAlcanceTerritorial())
                .archivoConvenio(dto.getArchivoConvenio())
                .build();
    }
}