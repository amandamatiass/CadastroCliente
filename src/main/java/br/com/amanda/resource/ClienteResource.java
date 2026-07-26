package br.com.amanda.resource;

import br.com.amanda.model.Cliente;
import br.com.amanda.service.ClienteService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    @Inject
    ClienteService clienteService;

    @POST
    public Response cadastrar(@Valid Cliente cliente) {
        Cliente novoCliente = clienteService.cadastrar(cliente);
        return Response.status(Response.Status.CREATED).entity(novoCliente).build();
    }

    @GET
    public List<Cliente> listar() {
        return clienteService.listarTodos();
    }

    @GET
    @Path("/{id}")
    public Cliente buscarPorId(@PathParam("id") Long id) {
        return clienteService.buscarPorId(id);
    }

    @PUT
    @Path("/{id}")
    public Cliente atualizar(@PathParam("id") Long id, @Valid Cliente cliente) {
        return clienteService.atualizar(id, cliente);
    }

    @DELETE
    @Path("/{id}")
    public Response excluir(@PathParam("id") Long id) {
        clienteService.excluir(id);
        return Response.noContent().build();
    }

}