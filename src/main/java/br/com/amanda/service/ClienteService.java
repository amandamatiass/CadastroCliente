package br.com.amanda.service;

import br.com.amanda.model.Cliente;
import br.com.amanda.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

@ApplicationScoped
public class ClienteService {

    @Inject
    ClienteRepository clienteRepository;

    public List<Cliente> listarTodos() {
        return clienteRepository.listAll();
    }

    public Cliente buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id);
        if (cliente == null) {
            throw new NotFoundException("Cliente com id " + id + " não encontrado");
        }
        return cliente;
    }

    @Transactional
    public Cliente cadastrar(Cliente cliente) {
        clienteRepository.persist(cliente);
        return cliente;
    }

    @Transactional
    public Cliente atualizar(Long id, Cliente dadosNovos) {
        Cliente cliente = buscarPorId(id);
        cliente.nome = dadosNovos.nome;
        cliente.email = dadosNovos.email;
        cliente.telefone = dadosNovos.telefone;
        return cliente;
    }

    @Transactional
    public void excluir(Long id) {
        Cliente cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }

}