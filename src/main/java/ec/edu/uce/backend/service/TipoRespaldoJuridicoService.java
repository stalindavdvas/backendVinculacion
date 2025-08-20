package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.TipoRespaldoJuridicoDTO;
import java.util.List;

public interface TipoRespaldoJuridicoService {
    List<TipoRespaldoJuridicoDTO> getAllTiposRespaldo();
    TipoRespaldoJuridicoDTO getTipoRespaldoById(Long id);
    TipoRespaldoJuridicoDTO createTipoRespaldo(TipoRespaldoJuridicoDTO tipoRespaldoDTO);
    TipoRespaldoJuridicoDTO updateTipoRespaldo(Long id, TipoRespaldoJuridicoDTO tipoRespaldoDTO);
    void deleteTipoRespaldo(Long id);
}