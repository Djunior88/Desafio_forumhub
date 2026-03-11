package com.forumhub.dto;

import com.forumhub.model.Topico;

public record DadosListagemTopicos(

        Long id,
        String titulo,
        String mensagem,
        String autor,
        String curso

) {

    public DadosListagemTopicos(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getAutor(),
                topico.getCurso()
        );
    }
}