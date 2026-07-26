package br.com.amanda.exception;

import br.com.amanda.dto.ErroResponseDTO;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable exception) {

        if (exception instanceof NotFoundException) {
            return build(Response.Status.NOT_FOUND, exception.getMessage(), null);
        }

        return build(Response.Status.INTERNAL_SERVER_ERROR,
                "Erro interno no servidor: " + exception.getMessage(), null);
    }

    private Response build(Response.Status status, String mensagem) {
        return build(status, mensagem, null);
    }

    private Response build(Response.Status status, String mensagem, java.util.List<String> detalhes) {
        ErroResponseDTO erro = detalhes == null
                ? new ErroResponseDTO(status.getStatusCode(), mensagem)
                : new ErroResponseDTO(status.getStatusCode(), mensagem, detalhes);

        return Response.status(status)
                .entity(erro)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}