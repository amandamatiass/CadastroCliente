package br.com.amanda.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ErroResponseDTO {

    public int status;
    public String mensagem;
    public LocalDateTime timestamp;
    public List<String> detalhes;

    public ErroResponseDTO() {
        this.timestamp = LocalDateTime.now();
    }

    public ErroResponseDTO(int status, String mensagem) {
        this();
        this.status = status;
        this.mensagem = mensagem;
    }

    public ErroResponseDTO(int status, String mensagem, List<String> detalhes) {
        this(status, mensagem);
        this.detalhes = detalhes;
    }
}