package br.org.gefal.models.dtos;

import java.util.List;

public record PaginacaoDTO<T> (Integer pagina, Integer itensPagina, Long totalRegistros, List<T> dados){}
